### C ve Sistem Programcıları Derneği
### Java ile Uygulama Geliştirme 1
### Eğitmen: Oğuz KARAN

##### Maven ile Kütüphane Kullanımı

Genel olarak bir kütüphane `maven` build aracı ile aşağıdakilerden biri ya da birkaçından kullanılabilir:
1. Uygulama geliştirilirken kullanılan host makinenin içerisindeki `maven local repository` ile kullanılabilir. Bu repository maven programı geçerli veya geçersiz ilk kez çalıştırıldığında genel olarak `.m2` isimli bir directory biçiminde yaratılır. Bu directory'nin aslında default ismi ve default yeri değiştirilebilir. Ancak pratikte özel durumlar dışında ismi ve yeri değiştirilmez. mvn programı install seçeneği ile doğrudan çalıştırıldığında konfigürasyona göre ilgili kütüphane maven local repository'ye yüklenir. Aşağıda linki verilen demo uygulamayı inceleyiniz:
 [001-DemoMavenLocalAndSystemScope](https://github.com/oguzkaran/JavaApp1-Aug-2025/tree/main/src/Projects/001-DemoMavenLocalAndSystemScope)
 
2. Projenin içerisinden ancak başka bir path'den kullanılabilir. Genelde bu kullanımda kütüphane, proje içerisinde bir directory'ye konuşlandırılır ve dependency olarak `<systemPath>` içerisinde belirtilerek projeye dahil edilir. Bu kullanımda kütüphanenin update edilmesi gibi durumlarını yönetmek zor olabilmektedir. Bu sebeple, bu kullanımda maven uzun zamandır uyarı vermektedir. Bu uyarı bu kullanımın deprecated olduğu ve ileride devre dışı kalacağına yöneliktir. Aşağıda linki verilen demo uygulamayı inceleyiniz:
[001-DemoMavenLocalAndSystemScope](https://github.com/oguzkaran/JavaApp1-Aug-2025/tree/main/src/Projects/001-DemoMavenLocalAndSystemScope)
 
3. Özel olarak configure edilmiş ve kütüphanelerin uygun şekilde maven tarafından install edilebildiği remote repository'lerden kullanılabilir. Bu tarz bir repository oluşturmanın Java ve maven dışında da ayrıntıları vardır. Burada bu tarz bir server'ı oluştrma ele alınmayacaktır. Github maven remote repository oluşturmayı destekler. Burada github üzerinde remote repository oluşturmayı ele alacağız ve kurs boyunca genel kütüphanelerimizi remote repository'lere içerisine atıp oradan kullanacağız. Github üzerinde remote bir repository oluşturmanın ve remote repository'ye install etmenin genel adımları şunlardır:

```
git clone https://github.com/oguzkaran/javaapp1-aug-2025-maven-repo
```

```
git clone https://github.com/oguzkaran/javaapp1-aug-2025-maven-repo
```

```
git config --global user.email "your email"
```


 Klonlanan repository'ye ilgili kütüphane dosyasının maven ile install edilmesi için aşağıdaki örnek komut kullanılabilir:

```
mvn install:install-file -DgroupId=org.csystem -DartifactId=org-csystem-util -Dversion=1.0.0 -Dfile=../jars/org-csystem-util-1.0.0.jar -Dpackaging=jar -DgeneratePom=true -DlocalRepositoryPath=. -DcreateChecksum=true
```

```
git add -A . && git commit -m "released version 1.0.0"
```

```
git push
```

console ile add, commit ve push işlemi için güvenlik açısından bazı github konfigürasyonları gerekir. İstenirse github desktop daha görsel kullanılan araçlar ile de yapılabilir.

Github'ın maven repository için default olarak belirlediği url (uniform resource location) için genel biçimi şu şekildedir:

```
https://raw.github.com/<github username>/<github repository name>/<branch name>`
```

Örneğin

```
https://raw.github.com/oguzkaran/javaapp1-aug-2025-maven-repo/main
```

```
https://raw.github.com/oguzkaran/javaapp1-aug-2025-karandev-maven-repo/main
```



Burada default branch name `main` ismi ile belirlenir. Remote repository'ler `<repositories>` elemanı altında pom dosyasında belirtilir.
```xml
<repositories>  
    <repository>  
        <id>javaapp1-aug-2025-maven-repo</id>  
        <url>https://raw.github.com/oguzkaran/javaapp1-aug-2025-maven-repo/main</url>  
    </repository>  
  
    <repository>  
        <id>javaapp1-aug-2025-karandev-maven-repo</id>  
        <url>https://raw.github.com/oguzkaran/javaapp1-aug-2025-karandev-maven-repo/main</url>  
    </repository>  
</repositories>
```

4. Apache firmasının sunduğu Maven Central denilen bir server'dan kullanılabilir. Bu durumda ilgili kütüphanenin bu server içerisinde install edilmesi gerekir. Maven central kullanımı ileride ele alınacaktır.

Maven bir kütüphanenin dependency'sini gördüğünde eğer 2. kullanım durumu yoksa aramayı belli bir sırada yapar. Bu sıra şu şekildedir:
- maven local repository

- maven central

- maven remote repositories

Eğer maven central'da veya maven remote repository'de bulursa yine maven local repository'ye indirir. Yani sonuçta maven 2. kullanım hariç kütüphaneyi maven local repository'den kullanır.

##### Yazılımda Test Süreçleri

Yazılımda test süreçleri ürün geliştirmenin önemli bir aşamasını oluşturmaktadır. Bazı yazılımlarda, ürünün her şeyiyle doğru olması kritik öneme sahip olabilmektedir. Bazı yazılımlarda hata toleransları olabilir. Gerektiğinde düzeltilebilir.

Eskiden yazılım geliştirmede test süreçleri lüks olarak değerlendiriliyordu. Bu nedenle yalnızca büyük firmalar test bölümleri barındırıyorlardı. Ancak günümüzde yazılımda kalite (software quality) bilinci daha fazla artmış ve test süreçleri daha bilinir ve kullanılır hale gelmiştir.

Yazılımda test süreçleri için çeşitli stratejiler kullanılabilmektedir. Test işlemi en aşağı düzeyde programcının kendi yazdığı kodları test etmesi ile başlar. Buna "birim testi (unit testing)" denir. Programcı genel olarak, yazmış olduğu bir metodun doğru çalışıp çalışmadığını test eder (duruma göre "etmelidir"). İşte burada bir metot bir "birim (unit)" olarak düşünülür. Bir yazılımda aslında parçalar bir araya getirilir. Yani metotlar çağrılarak yazılım geliştirilir. Bu bir araya getirme işlemi sonucunda genellikle parçalar yeniden test edilir. Buna da "entegrasyon testi (integration testing)" denilmektedir. Yazılımın önemli parçalarına "modül (module)" denir. Modüller de ayrı ayrı test edilebilir. Buna da "modül testi (module testing)" denir. Nihayet ürün oluşturulur ve bir bütün olarak test edilir. Genellikle bu testlere "kabul testleri (acceptance testing)" denir. Ürün bir bütün olarak önce kurum içerisinde test bölümleri tarafından test edilir. Genellikle bu testlere "alfa testi (alpha testing)" denir. Sonra ürün seçilmiş bazı son kullanıcılara dağıtılır ve gerçek hayat testine sokulur. Buna genellikle "beta testi (beta testing)" denir.


Birim testi için pratikte şu 3 yaklaşımdan biri uygulanır:

- Hiç birim testi yapmamak: Bu durum yazılım geliştirmede tavsiye edilmese de bir takım özel sebeplerden dolayı firmalar tarafından uygulanabilmektedir. Örneğin geliştirici ekibin sayı olarak azlığı, projenin deadline'ının kısa olması, rakip firmalardan önce ürünü çıkarma kaygısı vb. durumlarda karşılaşılabilmektedir. Buradaki yaklaşım programcının hiç test yapmaması değil, programcıdan bir test beklentisi olmaması ya da özellikle test yapmasının istenmemesi gibi düşünülebilir. Şüphesiz programcı geliştirme sürecinde belirli ölçüde test yapacaktır.

- Katı katıya birim testi yapmak: Bu durumda neredeyse her birim test edilir. Örneğin bir metodun basit ya da karmaşık olmasına bakılmaksızın birim testi yapılır. Bu durumda zaman kaybı olmaması için birim testi yapan programcıların ayrı olması ideal bir durumdur. Şüphesiz herhangi bir zaman kısıtı yoksa ya da zaman çok uzunsa da uygulanabilir.

- Gereken birimler için birim testi yapmak: Aslında görünürde en ideal durum budur. Görece basit birimler test edilmez ya da detaylı olarak test edilmez. Bu durumda hangi birimlerin test edileceğinin, hangi birimlerin belirli ölçüde test edileceğinin, hangi birimlerin test edilmeyeceğinin belirlenmesi önemlidir. Bu da geliştiriciler ve yöneticiler açısından tecrübe gerektirebilir.

Birim testleri genel olarak iki şekilde yapılır: manuel birim testleri, bazı araçlar ile otomatik olarak yapılan birim testleri. Pratikte duruma göre ikisi de tercih edilebilse de otomatik araçlar ile yapılan testler belirli ölçüde testi yapan programcının gereksiz kodları yazmasını engellediğinden daha çok tercih edilir. Hatta bazı firmalar kendi birim testi araçlarını da yazarlar.

Java'da temel birim testi aracı **JUnit** olsa da Spring gibi popüler framework'lere ait olan ya da olmayan bir çok farklı araç da söz konusudur. Birim testleri IDE programlar ve build araçları ile daha kullanışlı hale gelir. Aslında bu araçların temel amacı birim testini yapan programcının test işlemini mümkün olduğunca otomatize etmektir. Bu araçlar ile çoğu durumda, her zaman yazılması gereken kodları programcıya bırakılmaz. Bu durumda programcı için önemli olan yani odaklanması gereken test senaryolarını belirlemek ve yazmaktır. Bu senaryolar için her zaman genel olan durumlar söylenemez. Test edilecek birimin ne olduğuna göre, nasıl test edileceğine göre vb. durumlar için değişiklik gösterebilir.

Birim test araçlarının çoğunda kullanılan genel bazı terimler vardır: **setup, teardown, input, expected, actual vb.**

**setup:** Test metodunun çağrılmasından önce yapılması gereken ilk işlemlerdir.
**teardown:** Test metodunun çağrılmasından sonra yapılması gereken son işlemlerdir.
**input:** Test yapılacak birimin girdisidir.
**expected:** Test yapılacak birimin beklenen sonucudur.
**actual:** Test yapılmış birimden elde edilen sonuçtur.

Şüphesiz her birim için bu kavramların kullanılması gerekmez.

**Anahtar Notlar:** Test işlemlerinde karşılaştığımız önemli iki terim vardır: **Verification & Validation (V&V)**. Verification, yazılmış olan kodun doğru çalışmasıdır. Validation ise kodun doğru işi yapmasıdır.

##### var Değişkenler

`var` sözcüğü Java 10 ile birlikte dile eklenmiştir. `var` sonradan eklendiği için kullanıldığı yere göre değişken ismi veya anahtar sözcük gibi ele alınır. Bu tarz sözcüklere programlamada `contextual keyword` de denildiğini anımsayınız. var yalnızca yerel değişkenlerde ve Java 11 ile birlikte ileride ele alacağımız `lambda ifadeleri` ile birlikte kullanılabilmektedir. var değişkenlerin ilk değerlenmesi (initialization) zorunludur. Derleyici ilk değer olarak verilen ifadenin türüne göre değişkenin türünü tespit eder. Derleyicinin bir değişkenin türünü tespit etmesi kavramına **type inference** ya da **type deduction** denir. var değişkenlerin türleri çalışma zamanında değişmez. Anımsanacağı gibi Java'da bir değişkenin türü hiç bir zaman değişmez.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = 10;  
        var b = 3.4;  
        var c = "ankara";  
        var d  = a++;  
        var e = 3.4F;  
  
        Console.writeLine("a = %d, b = %f, c = %s, d = %d, e = %f", a, b, c, d, e);  
    }  
}
```

>Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a; //error  
  
        a = 10;  
    }  
}
```

var değişkenler for döngü deyiminde de kullanılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Random;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var random = new Random();  
        var n = Console.readInt("Input count:");  
  
        for (var i = 0; i < n; ++i)  
            Console.write("%d ", random.nextInt(1, 100));  
  
        Console.writeLine();  
    }  
}
```

var değişkenler for-each döngüsünde de kullanılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.util.array.ArrayUtil;  
  
import java.util.Random;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var random = new Random();  
        var n = Console.readInt("Input count:");  
        var a = ArrayUtil.generateRandomArray(random, n, 1, 100);  
          
        for (var val : a)  
            Console.write("%d ", val);  
  
        Console.writeLine();  
    }  
}
```

var değişkenler virgül ile ayrılacak şekilde bildirilemez

```java
package org.csystem.app;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = 10, b = 20;   //error
  
  
    }  
}
```

`var değişkenler` mümkün olduğunca kullanılmalıdır. Bu anlamda bazı programcılar temel türler (primitive types) dışında mümkün olduğunca kullanmayı tercih ederler. Biz, tür ne olursa olsun kullanılabildiği her yerde kullanmayı tercih edeceğiz (always applicable).

**Anahtar Notlar:** var değişkenlere ilişkin diğer detaylar konular içerisinde ele alınacaktır.

##### Kodun Çalışma Süresinin Ölçülmesi

Bazen program içerisinde bir kod parçasının (code snippet) ne kadar sürede tamamlandığının ölçülmesi gerekebilir. Bu işlem, kod parçasının başında o an ki zaman bilgisi alınıp, kodun bitiminde de tekrar zaman bilgisi alınarak hesaplanabilir. Bu zaman, takvim zamanı (calendar time) çok hassas işlemlerde kullanılamaz. Bu durumda daha hassas ölçümler yapabilen yine zamana bağlı olarak hesaplanabilen değerler kullanılmalıdır. Bu işlemi yapmanın Java'da birden fazla yolu bulunmaktadır. Ayrıca 3. parti olarak yazılmış kütüphanelerin çeşitli sınıfları da kullanılabilmektedir. Hatta programcı isterse kendisi de böyle bir işlem için sınıf ya da sınıflar yazabilir. Bu 3. parti olarak yazılmış kütüphaneler içerisinde popüler olarak kullanılan iki tanesinde `StopWatch` isimli sınıflar bu işlem için tasarlanmışlardır. Bu popüler kütüphaneler tipik olarak `Google guava` ve `Apache commons` kütüphaneleridir. Aslında bu kütüphanelerde pek çok yardımcı sınıf ve metot da bulunmaktadır

System sınıfının static **currentTimeMillis** metodu 01.01.1970 00:00:00 UTC (geceyarısı) zamanından (epoch time) çağrıldığı tarih zamana kadar geçen milisaniye sayısına geri döner. Bu durumda süresi ölçülecek kodun başında ve sonunda bu metot çağrılır ve geri döndürdüğü değerlerin farkı alınır ve istenen zaman biriminde hesaplanabilir
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.util.numeric.NumberUtil;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var start = System.currentTimeMillis(); 
         
        Console.writeLine(NumberUtil.isPrime(6750161072220585911L) ? "Asal" : "Asal değil");  
        
        var end = System.currentTimeMillis();  
        var seconds = (end - start) / 1000.;  
  
        Console.writeLine("Duration:%f", seconds);  
    }  
}
```

System sınıfının static **nanoTime** metodu, `currentTimeMillis` metodundan görece daha hassas olacak şekilde bir bilgi döndürür. Bu bilgi nano-saniye mertebesindedir. Hassas ölçümlerde bu metodun kullanılması tavsiye edilir. Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.util.numeric.NumberUtil;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var start = System.nanoTime();  
        
        Console.writeLine(NumberUtil.isPrime(6750161072220585911L) ? "Asal" : "Asal değil");  
        
        var end = System.nanoTime();  
        var seconds = (end - start) / 1_000_000_000.;  
  
        Console.writeLine("Duration:%f", seconds);  
    }  
}
```

`Google Guava` kütüphanesinin maven dependency bilgisi notun yazıldığı tarihte şu şekildedir:

```
<dependency>  
    <groupId>com.google.guava</groupId>  
    <artifactId>guava</artifactId>  
    <version>33.4.8-jre</version>  
</dependency>
```

Aşağıdaki demo örnekte `Google Guava` kütüphanesinin `StopWatch` sınıfı kullanılmıştır

```java
package org.csystem.app;  
  
import com.google.common.base.Stopwatch;  
import com.karandev.io.util.console.Console;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.concurrent.TimeUnit;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var stopwatch = Stopwatch.createStarted();  
  
        Console.writeLine(NumberUtil.isPrime(6750161072220585911L) ? "Asal" : "Asal değil");  
  
        stopwatch.stop();  
  
        var seconds = stopwatch.elapsed(TimeUnit.MILLISECONDS) / 1000.;  
  
        Console.writeLine("Duration:%f", seconds);  
    }  
}
```

`Apache Commons Lang` kütüphanesinin maven dependency bilgisi notun yazıldığı tarihte şu şekildedir:

```
<dependency>  
    <groupId>org.apache.commons</groupId>  
    <artifactId>commons-lang3</artifactId>  
    <version>3.18.0</version>  
</dependency>
```

Aşağıdaki demo örnekte `Apache Commons Lang` kütüphanesinin `StopWatch` sınıfı kullanılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.apache.commons.lang3.time.StopWatch;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.concurrent.TimeUnit;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var stopwatch = new StopWatch();  
  
        stopwatch.start();  
  
        Console.writeLine(NumberUtil.isPrime(6750161072220585911L) ? "Asal" : "Asal değil");  
  
        stopwatch.stop();  
  
        var seconds = stopwatch.getTime(TimeUnit.MILLISECONDS) / 1000.;  
  
        Console.writeLine("Duration:%f", seconds);  
    }  
}
```

```
<dependency>  
    <groupId>org.csystem</groupId>  
    <artifactId>org-csystem-diagnostics</artifactId>  
    <version>1.0.0</version>  
</dependency>
```

kütüphanesinde bulunan `StopWatch` sınıfı ve kullanımı.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.diagnostics.StopWatch;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.concurrent.TimeUnit;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var stopwatch = StopWatch.createStarted();  
  
        Console.writeLine(NumberUtil.isPrime(6750161072220585911L) ? "Asal" : "Asal değil");  
  
        stopwatch.stop();  
  
        var seconds = stopwatch.elapsedTime(TimeUnit.MILLISECONDS) / 1000.;  
  
        Console.writeLine("Duration:%f", seconds);  
    }  
}
```

```java
package org.csystem.diagnostics;  
  
import java.util.concurrent.TimeUnit;  

public class StopWatch {  
    private long m_start;  
    private long m_stop;  
  
    public static StopWatch create()  
    {  
        return new StopWatch();  
    }  
  
    public static StopWatch createStarted()  
    {  
        return (new StopWatch()).start();  
    }  
  
    public StopWatch start()  
    {  
        m_start = System.nanoTime();  
        return this;  
    }  
  
    public StopWatch stop()  
    {  
        m_stop = System.nanoTime();  
        return this;  
    }  
  
    public long elapsedTime(TimeUnit timeUnit)  
    {  
        return timeUnit.convert(m_stop - m_start, TimeUnit.NANOSECONDS);  
    } 
}
```

##### Değişken Sayıda Argüman Alan Metotlar

Değişken sayıda argüman alan metotlara Java dünyasında **variable length arguments method** ya da kısaca **varargs** method denir. Metot yazılırken `... (ellipsis)` atomu kullanıldığından bazı kaynaklar bu tarz metotlara **ellipsis parametreli metotlar** da denilmektedir. 

Değişken sayıda argüman alan metodun, değişken sayıda argüman alabilen parametresinin genel biçimi şu şekildedir

```java
<tür ismi>...<değişken ismi>
```

Örneğin, 

```java
void printInts(int...ints)
```

Ellipsis parametresi metot bildirimi açısından bir dizi referansıdır.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        Util.printInts(10, 20, 30);  
        Util.printInts(10, 20);  
        Util.printInts();  
    }  
}  
  
class Util {  
    public static void printInts(int...ints)  
    {  
        for (var a : ints)  
            Console.write("%d ", a);  
  
        Console.writeLine();  
    }  
}
```

Ellipsis parametresi metodun son parametresi olmalıdır. Bu durumda bir metodun birden fazla ellipsis parametresi olamaz.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        Util.printInts("Values", 10, 20, 30);  
        Util.printInts("Değerler", 10, 20);  
        Util.printInts("Boş");  
    }  
}  
  
class Util {  
    public static void printInts(String prompt, int...ints)  
    {  
        Console.write("%s:", prompt);  
        for (var a : ints)  
            Console.write("%d ", a);  
  
        Console.writeLine();  
    }  
}
```

Hem ellipsis parametreli hem de aynı türden dizi parametreli bir metot overload edilemez. Yani ellipsis parametresi dizi referans parametresine göre imzayı değiştirmez

```java
class Util {  
    public static void printInts(String prompt, int...ints)  //error
    {  
        //...
    }  
  
    public static void printInts(String prompt, int[]ints)  //error
    {  
        //... 
    }  
}
```

Aşağıdaki demo örnekteki birinci çağrıda `int` parametreli, ikinci çağrıda ise `int...` parametreli metot seçilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        Sample.foo(10); //1  
        Sample.foo(10, 20); //2  
    }  
}  
  
class Sample {  
    public static void foo(int a)  
    {  
        Console.writeLine("foo, int");  
    }  
  
    public static void foo(int...a)  
    {  
        Console.writeLine("foo, int...");  
    }  
}
```

Aşağıdaki demo örnekte `int -> long` dönüşümü  `int -> int...` dönüşümünden daha kaliteli olduğunda `long` parametreli metot çağrılır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        Sample.foo(10);  
    }  
}  
  
class Sample {  
    public static void foo(long a)  
    {  
        Console.writeLine("foo, long");  
    }  
      
    public static void foo(int...a)  
    {  
        Console.writeLine("foo, int...");  
    }  
}
```

Aşağıdaki demo örnekte `int -> int...` dönüşümü  `int -> long...` dönüşümünden daha kaliteli olduğunda `int...` parametreli metot çağrılır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        Sample.foo(10);  
    }  
}  
  
class Sample {  
    public static void foo(long...a)  
    {  
        Console.writeLine("foo, long...");  
    }  
  
    public static void foo(int...a)  
    {  
        Console.writeLine("foo, int...");  
    }  
}
```

##### git Versiyon Kontrol Sistemi

git, özellikle yazılım geliştirmede kullanılan bir versiyon takip aracıdır. git, 2005 senesinde `Linus Torvalds` tarafından `Linux çekirdek projesi (Linux Kernel Project)` kapsamında geliştirilmiştir. İlerleyen senelerde pek çok firma ve geliştirici tarafından kullanılır duruma gelmiştir. git'in önemli iki özelliği `dağıtık (distributed)` olması ve güvenli bir biçimde yapılan işlemlerin geçmişini (history) tutabilmesidir. Dağıtık demekle, git ile çalışan bir proje bulunduğu ana bilgisayarın dışında başka bilgisayarlara da kopyalanıp aynı anda geliştirme yapılabilmektedir. Kendi lokalinde çalışan yazılımcılar aynı zamanda yaptıklarını ana bilgisayara aktarabilirler ve bütün bu yapılanların geçmişi git tarafından tutulur ve kopyalayan da kendi lokalinde bu geçmişe sahip olabilir. git üzerinde burada anlatılanların ve diğer detaylar için bir terminolojisi bulunur. git günümüzde pek çok IDE veya benzeri uygulamalar tarafında görsel olarak da desteklenmektedir.
###### git Kurulumu

git komut satırından çalışan bir uygulamadır. Tipik olarak tüm sistemler için geliştirilmiştir. Unix/Linux sistemleri ve Mac OS X sistemleri için ilgili paket yöneticisi kullanılarak kurulabilmektedir. Windows için [git download](https://git-scm.com/downloads/win) bağlantısından kurulum detayları incelenebilir.

###### Temel Kavramlar

**1. Repository:** Proje dosyalarının bulunduğu yerdir (storage space). git'de repository ikiye ayrılır:
- Local Repository: Proje dosyalarının yerel makinedeki kopyalarıdır.
- Remote Repository: Projenin ana dosyalarının bulunduğu yerdir. 

**2. Commits:** Projenin belirli bir zamandaki anlık durumudur (snapshot). Her commit işlemi unique olarak bir hash bilgisine sahiptir ve yapılan değişiklerinin belirlenebildiği bir mesaj bilgisine sahiptir. Bu sayede proje geçmişi izlenebilir.

**3: Branches:** Geliştirme aşamasında ayrı bir yolu belirtir. Default branch `main` ya da `master` olarak adlandırılır. Programcı kendisi de branch'lar oluşturabilmektedir.

**4. Merge:** Bir branch'daki değişiklikleri bir araya getirme yani entegre etme işlemidir. Bu anlamda bazı conflict durumları olabilir. Merge işlemi sırasında confilict'ler çözülür.

**5. Clone:** Bir remote repository'nin yerel bir kopyasının oluşturulması işlemidir. Bu kopya tüm branch'ları ve commit geçmişini içerir. 

**6. Pull:** Remote repository'ki güncellemeleri almak ve yerel repository'ye eklemek anlamında kullanır.

**7. Push:** Yerel değişikliklerin remote repository'ye gönderilerek diğer kişilerin de kullanımına açılmasıdır. 

Bir repository'nin lokalde kopyası aşağıdaki komut ile yapılabilir:

```
git clone https://github.com/oguzkaran/JavaApp1-Aug-2025-case-study.git
```

```
git branch
```

komutu ile o repository içerisindeki tüm branch'lar listelenir. Aktif branch'n (checkout) başında `*` karakteri bulunur.  Bir branch yaratıp o branch'a checkout yapılması için `git checkout` komutu `-b` seçeneği ile kullanılmalıdır. 

```
git checkout -b feature/tcpconnection/okrn
```

Varolan bir branch'a checkout yapılması için `-b` seçeneği kullanılmaz

```
git checkout feature/tcpconnection/okrn

```

```
git status
```

komutu ile repository'nin o anki durumu incelenebilir. Yapılmış olan bir değişiklik 

```
git add .
```

komutu ile eklenebilir. Burada `.` tüm değişiklikler anlamında isterse programcı ilgili dosyaları yazarak istediği dosyaları ekleyebilir (to be staged).

```
git rm -r --cached .
```

komutu ile git'e eklenmiş olanlar geri alınabilir (rollback/to be unstaged). `-r` seçeneği `recursive` anlamına gelir.

```
git commit -m "initial commit App.java"
```


```
git push
```

komutu ile lokalden remote repository'ye aktarım yapılabilir. Burada remote repository'nin konuşlandığı server'ın konfigürasyonu yapılması gereken bazı ek işlemler olabilir. Bu git doğrudan uygulamasına ilişkin bir konu değildir. 

```
git pull
```

komutu ilgili branch'ın son durumu lokale çekilebilir.

##### BigDecimal ve BigInteger sınıfları

Bu sınıflar `java.math` paketi altından bildirilmişlerdir. `BigDecimal` sınıfı ile gerçek sayı işlemlerine ilişkin yuvarlamaların (rounding) nasıl yapılacağı belirlenebilir. Bu anlamda yuvarlama yapılmaması da belirlenebilir. `BigInteger` sınıfı long türü sınırları dışında kalan çok büyük ya da çok küçük sayılar ile de çalışılabilmesini sağlar. Bu sınıflar ile yapılan işlemler çok fazla makine komutu gerektirdiğinden maliyetli oldukları da unutulmamalıdır. Yani, bu sınıfların gerekmediği halde kullanılması gibi durumlara dikkat edilmelidir. Her ikisi de `immutable` sınıflardır. Bu sınıflar `java.lang` paketi içerisindeki `Number` sınıfından türetilmiştir.

###### BigDecimal Sınıfı

Anımsanacağı gibi  `IEEE 754` formatında yuvarlama hataları (rounding errors) söz konusu olabilmektedir. 

Aşağıdaki demo örneği çeşitli değerler ile çalıştırıp sonuçları gözlemleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var a = Console.readDouble("Input first number:");  
            var b = Console.readDouble("Input second number:");  
            var c = Console.readDouble("Input third number:");  
            var d = a + b;  
  
            Console.writeLine("a = %.20f", a);  
            Console.writeLine("b = %.20f", b);  
            Console.writeLine("c = %.20f", c);  
            Console.writeLine("d = %.20f", d);  
  
            if (c == d)  
                break;  
        }  
    }  
}
```


Yukarıdaki demo örnek için eşitlik karşılaştırması doğrudan yapılamayacağından farklı bir yaklaşım olarak aşağıdaki bir yöntem kullanılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var a = Console.readDouble("Input first number:");  
            var b = Console.readDouble("Input second number:");  
            var c = Console.readDouble("Input third number:");  
            var d = a + b;  
  
            Console.writeLine("a = %.20f", a);  
            Console.writeLine("b = %.20f", b);  
            Console.writeLine("c = %.20f", c);  
            Console.writeLine("d = %.20f", d);  
  
            if (Math.abs(c - d) < 0.000001)  
                break;  
        }  
    }  
}
```

 `Jupiter` test kütüphanesindeki `assertEqual` metotlarının double ve float parametreli delta değerini de alan overload'ları bulunur. 

BigDecimal sınıfının String parametreli ctor'u ile alınan yazı içsel olarak sayı biçiminde ele alınır. Bu durumda alınan yazı sayıya çevrilemeyecek bir formattaysa exception oluşur. Sınıfın pek çok ctor'u bulunur. Sınıfın sayılarla tipik işlemlerin yapılabildiği pek çok metodu bulunur. Örneğin, `add` metodu iki tane `BigDecimal`'ı toplamak için kullanılır. Bu işlemler belirlenen yuvarlama yöntemine göre yapılır. BigDecimal sınıfının equals metodu ile eşitlik karşılaştırması yapılabilir. Eşitlik karşılaştırması da yine belirlenen yuvarlama yöntemine göre yapılır.

Aşağıda demo örnekte yuvarlama hatası oluşmayacak şekilde BigDecimal nesneleri yaratılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.math.BigDecimal;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var a = new BigDecimal(Console.read("Input first number:"));  
            var b = new BigDecimal(Console.read("Input second number:"));  
            var c = new BigDecimal(Console.read("Input third number:"));  
            var d = a.add(b);  
  
            Console.writeLine("a = %.200f", a);  
            Console.writeLine("b = %.200f", b);  
            Console.writeLine("c = %.200f", c);  
            Console.writeLine("d = %.200f", d);  
  
            if (c.equals(d))  
                break;  
        }  
    }  
}
```

Console sınıfının readBigDecimal isimli metotları da vardır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var a = Console.readBigDecimal("Input first number:");  
            var b = Console.readBigDecimal("Input second number:");  
            var c = Console.readBigDecimal("Input third number:");  
            var d = a.add(b);  
  
            Console.writeLine("a = %.200f", a);  
            Console.writeLine("b = %.200f", b);  
            Console.writeLine("c = %.200f", c);  
            Console.writeLine("d = %.200f", d);  
  
            if (c.equals(d))  
                break;  
        }  
    }  
}
```


Bölme işlemi önemlidir. Bölme işlemi yapan metotlar için (divide metotları) sayının ondalık kısmının ne kadar olacağı ve geri kalan basamaklarının nasıl yuvarlanacağı belirlenmelidir. Bu durumda tek parametreli divide metodunda elde edilen ondalık kısmı Matematiksel olarak sonsuz ise exception oluşur.

Aşağıdaki demo örnekte exception oluşabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.math.RoundingMode;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readBigDecimal("Input first number:");  
        var b = Console.readBigDecimal("Input second number:");  
        var c = a.divide(b);  
  
        Console.writeLine("a = %.200f", a);  
        Console.writeLine("b = %.200f", b);  
        Console.writeLine("c = %.10f", c);  
    }  
}
```

divide metodunun aşağıdaki overload'unda noktadan sonra kaç basamağa kadar yuvarlanacağı ve geri kalan basamakların nasıl yuvarlanacağı belirlenebilmektedir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.math.RoundingMode;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readBigDecimal("Input first number:");  
        var b = Console.readBigDecimal("Input second number:");  
        var c = a.divide(b, 10, RoundingMode.HALF_UP);  
  
        Console.writeLine("a = %.200f", a);  
        Console.writeLine("b = %.200f", b);  
        Console.writeLine("c = %.10f", c);  
    }  
}
```


Bir BigDecimal nesnesi scale bilgisi belirtilmeden yaratıldığında default scale sıfır olarak ele alınır. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.math.RoundingMode;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readBigDecimal("Input first number:");  
        var b = Console.readBigDecimal("Input second number:");  
        var c = a.divide(b, RoundingMode.HALF_UP);  
  
        Console.writeLine("a = %.200f", a);  
        Console.writeLine("b = %.200f", b);  
        Console.writeLine("c = %.10f", c);  
    }  
}
```


BigDecimal sınıfının setScale metodu ile scale ve rounding mode bilgisi değiştirilebilir. Şüphesiz bu metot ilgili bilgileri değiştirilmiş yeni bir BigDecimal nesnesinin referansına geri döner

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.math.RoundingMode;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readBigDecimal("Input first number:");  
        var b = Console.readBigDecimal("Input second number:");  
  
        a = a.setScale(20, RoundingMode.HALF_UP);  
        var c = a.divide(b, RoundingMode.HALF_UP);  
          
        Console.writeLine("a = %.200f", a);  
        Console.writeLine("b = %.200f", b);  
        Console.writeLine("c = %.10f", c);  
    }  
}
```

BigDecimal sınıfının **compareTo** metodu karşılaştırma işlemi yapar. 
```java
a.compareTo(b)
```
çağrısı için geri dönüş değeri

```
-1 <=> a < b
0 <=> a == b
1 <=> a > b
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readBigDecimal("Input first number:");  
        var b = Console.readBigDecimal("Input second number:");  
  
        Console.writeLine(a.compareTo(b));  
    }  
}
```

BigDecimal sınıfının burada anlatılan dışında da pek çok metodu bulunmaktadır. Bu metotlar ilgili dökumanlardan incelenerek öğrenilebilir.

###### BigInteger Sınıfı

BigInteger sınıfı
$$(-2^{Integer.MAX\_VALUE}, 2^{Integer.MAX\_VALUE}) $$
aralığında tamsayı değerlerini tutabilmektedir. BigInteger sınıfının da yine pek çok metodu ve ctor'u bulunmaktadır. Yine BigInteger ile işlemlerin de yapıldığı metotlar da vardır. Yine eşitlik karşılaştırması için `equals` metodu kullanılabilmektedir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.math.BigInteger;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = new BigInteger(Console.read("Input first number"));  
        var b = new BigInteger(Console.read("Input second number"));  
        var c = a.add(b);  
  
        Console.writeLine(c);  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readBigInteger("Input first number");  
        var b = Console.readBigInteger("Input second number");  
        var c = a.add(b);  
  
        Console.writeLine(c);  
    }  
}
```


Aşağıdaki factorial metodunu inceleyiniz

```java
public static BigInteger factorial(BigInteger n)  
{  
    var result = BigInteger.ONE;  
  
    for (var i = BigInteger.TWO; i.compareTo(n) <= 0; i = i.add(BigInteger.ONE))  
        result  = result.multiply(i);  
  
    return result;  
}
```

BigInteger sınıfında çok kullanılan bazı değerler için public static ve final olarak bildirilmiş veri elemanları bulundurulmuştur. Bu elemanların isimleri şunlardır: `ONE, TWO, TEN, ZERO`

BigInteger sınıfının `Random` parametreki ctor'ları ile rassal olarak sayı üretilebilir. numBits parametreli ctor'u ile
$$[0, 2^{numBits} - 1]$$
aralığında düzgün dağılıma (uniformly distributed) sahip rassal sayı üretilebilir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.math.BigInteger;  
import java.util.Random;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var random = new Random();  
        var n = Console.readInt("Input count:");  
  
        while (n-- > 0) {  
            var a = new BigInteger(256, random);  
  
            if (random.nextBoolean())  
                a = a.negate();  
  
            Console.writeLine(a);  
        }  
    }  
}
```

Bu sınıfın da yine pek çok işlem yapan metodu bulunur. Bu metotlar dokümanlardan incelenebilir. Yine, `compareTo` metodu ile karşılaştırma yapılabilir.

Aşağıdaki isPrime metodunu inceleyiniz

```java
public static boolean isPrime(BigInteger a)  
{  
    if (a.compareTo(BigInteger.ONE) <= 0)  
        return false;  
  
    if (a.remainder(BigInteger.TWO).equals(BigInteger.ZERO))  
        return a.equals(BigInteger.TWO);  
  
    if (a.remainder(THREE).equals(BigInteger.ZERO))  
        return a.equals(THREE);  
  
    if (a.remainder(FIVE).equals(BigInteger.ZERO))  
        return a.equals(FIVE);  
  
    if (a.remainder(SEVEN).equals(BigInteger.ZERO))  
        return a.equals(SEVEN);  
  
    for (var i = ELEVEN; i.multiply(i).compareTo(a) <= 0; i = i.add(BigInteger.TWO))  
        if (a.remainder(i).equals(BigInteger.ZERO))  
            return false;  
  
    return true;  
}
```

Aşağıdaki demo örnekte aynı sayılar için isPrime metotlarının hızlarını gözlemleyiniz. BigInteger overload'u `org.csystem.util` kütüphanesine `2.1.0` versiyonu ile eklenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.apache.commons.lang3.time.StopWatch;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.math.BigInteger;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var stopWatch = new StopWatch();  
          
        stopWatch.start();  
        Console.writeLine(NumberUtil.isPrime(710584055392819667L));  
        stopWatch.stop();  
        Console.writeLine("%f seconds", stopWatch.getNanoTime() / 1_000_000_000.);  
  
        stopWatch.reset();  
  
        stopWatch.start();  
        Console.writeLine(NumberUtil.isPrime(BigInteger.valueOf(710584055392819667L)));  
        stopWatch.stop();  
        Console.writeLine("%f seconds", stopWatch.getNanoTime() / 1_000_000_000.);  
    }  
}
```
##### Linux Dizin Yapısı

`Linux Foundation Group`, `UNIX` sistemlerindeki dizin (directory) yapısını standardize etmeye çalışmıştır. Bu standarda `File System Hierarchy Standard` denir. Buna göre bazı dizinler ve anlamları şunlardır:

`/bin:` Burada kabuk (shell) komutlarına ilişkin executable dosyalar ve çeşitli utility programlar bulunur.

`/sbin:` Burada sisteme ilişkin aşağı seviyeli executable dosyalar ve çeşitli utility programlar bulunur. Örneğin sistemin boot edilmesi için gereken dosyalar buradadır. Genel olarak `/sbin` içerisindeki dosyalar normal kullanıcılar için değil sistem yöneticileri yani root kullanıcısı içindir.

`/boot:` Bu dizinde `boot loader` ve bazı çekirdeğe (kernel) ilişkin dosyalar bulunur. Linux dağıtımlarında `lilo`, `grub` gibi bazı popüler boot loader'lar kullanılır.

`/lib:` Burada `/bin` ve `/sbin` içerisinde bulunan programların kullandığı kütüphaneler bulunur.

`/dev:` Burada aygıt sürücülere (device driver) ilişkin dosyalar bulunmaktadır.

 `/etc:` Bu dizin "etcetera" sözcüğünün kısaltmasından oluşturulmuştur. İlk zamanlarda bu dizin diğer dizinlerde olmayacak şeyleri içeriyordu. Sonraki yıllarda burada olanlar da gittikçe belirgin olmaya başlamıştır. Bu dizinde genel olarak çeşitli konfigürasyon bilgileri tutulur. Bu nedenle etc ismi artık **editable text configuration** kısaltması olarak kullanılmaktadır

`/home:` Burada kullanıcılar için ayrılan dizinler tutulur. Normal olarak her kullanıcın kullanıcı ismine ilişkin bir dizini vardır.

`/mnt:` Kullanıcıların mount işlemi için kullanabilecekleri genel bir dizindir.

`/root:` Bu dizin root kullanıcısı için home dizini görevindedir.

`/media:` Bu dizin çıkarılabilir aygıtların (CDROM, Flash EPROM vb.) mount edildiği dizindir.

`/usr:` Burada kullanıcıların yerleştirdiği ya da install ettiği tüm yazılımlara ilişkin executable dosyalar, kütüphaneler ve bazı geliştirme araçları için gereken dosyalar bulunur. `/usr/bin` dizininde genel olarak dağıtıma ilişkin utility programlar bulunur. `/usr/local` lokal makinedeki programlar için düşünülmüştür.

`/var:` Bu dizin log dosyaları gibi sistemin çalışması sırasında sürekli güncellenen dosyaların tutulduğu bir dizindir. Bu dizinin de pek çok alt dizini vardır

`/sys:` Aygıt sürücülerin ve çekirdeğe ilişkin bazı dosyaların bulunduğu dizindir
 
`/tmp:` Geçici dosyalar için bulundurulan bir dizindir. Genellikle sistem kapatılırken silinmektedir

##### Sisteme Giriş (Login)

`UNIX` sistemlerinde her kullanıcıya bir username ve bir password verilir. Bir kullanıcı username ve password ile sisteme giriş (login) yapar. Sisteme giriş yapmak genellikle 3 yoldan yapılabilir:

1. **Text tabanlı bir terminal program ile:** Eğer sistemde bir Graphical User Interface (GUI) (tipik olarak Xwindow) yoksa bu yoldan giriş yapılır. Genellikle sunucu (server) sistemlere bu şekilde erişilir.

2. **GUI ile:** Eğer sistemde bir GUI varsa bunlarla giriş yapılabilir.

3. **Uzak bağlantı (remote) yoluyla:** Uzak bağlantı yoluyla erişim tipik olarak `ssh` ve `telnet` gibi bir protokolle text tabanlı olarak, VNC gibi protokol ile de GUI olarak yapılabilmektedir. Örneğin ssh ile bağlatı şu şekilde yapılabilir:

```
ssh oguz@192.168.1.123
```

Burada tipik olarak `oguz` kullanıcı ismi ve `@` işaretinden sonra yazılan bilgi ise uzak makinenin adres bilgisidir.
##### UNIX/Linux Sistemlerinde Yeni Kullanıcıların ve Grupların Yaratılması:

UNIX sistemlerinin çoğunda kullanıcılara ilişkin bilgiler text dosyalarda tutulur. Bu text dosyanın her satırı bir kullanıcıya ilişkin bilgilerden oluşur. `Linux` ve `BSD` sistemlerinde `/etc/passwd` dosyası kullanıcı bilgilerini tutan bir dosyadır. Her kullanıcının bilgisi burada tutulur. Bu dosya normal kullanıcılar için **read only** durumdadır. Yani bu dosyanın içeriğini normal kullanıcılar görüntüleyebilir ancak dosyada değişiklik yapamaz. Bir kullanıcıya ilişkin bilgiler `:` ile ayrılır ve toplam 7 tane sütun bulunur:

```
deniz:x:1001:1002:Deniz Karan,605,,,Junior:/home/deniz:/bin/bash
```

Buradaki 7 sütunun anlamları kabaca şu şekildedir:

1. Kullancı ismi

2. Kullanıcının password'üne ilişkin `encrypted` bir bilgidir. Eskiden kullanıcılar şifrelenmiş parola bilgileri bu dosyada saklanırdı. Bu anlamda şifrelenmiş bilgilerin şifrelemesi tek yönlü (one way) yapıldığı için bu bilginin elde edilmesinde bir sakınca görülmemiştir. Zamanla bu bilginin de görülmesi istenmediğinden `/etc/passwd` dosyasında `x` olarak yazılmaya başlandı. Bu bilgi ayrı bir dosyada saklanır duruma geldi. Bu bilgi tipik olarak `/etc/shodow` dosyası içerisinde saklanır ve bu dosyanın içeriği normal kullanıcılar tarafından okunamaz ve değiştirilemez.

3. Kullanıcı id'si her kullanıcı ismine karşılık verilir. İki kullanıcının id'si aynı olamaz. Tipik olarak `root` kullanıcısının id bilgisi sıfırdır.

4. Grup id'si her gruba karşılık verilir. Kullanıcıların ait olduğu grupların bilgileri de `/etc/group` dosyasında tutulur. Her yeni kullanıcı için default olarak ayrı bir grup oluşturulur

5. Kullanıcıya ilişkin bilgiler bulunur. Bilgiler virgül ile ayrılır. Bilgiler boş geçilebilir ancak genel olarak virgüller yine bulundurulur.

6. Kullanıcı dizinine ilişkin yol ifadesi belirtilir.

7. Kullanıcının sisteme ilk giriş yaptığında çalıştırılacak terminal program belirtilir. Buradaki program default olarak çalıştırılır. Linux sistemlerinde default olarak `bash` (Bourne Again Shell) kullanılır.

Öyleyse kullanıcı eklemek için tipik olarak `/etc/passwd` dosyasına uygun satırı eklemek gerekir. Tabi bu durumda kullanıcı dizini, password ve grup id gibi bilgilerin de oluşturulması gerekir. Bu işlemleri manuel olarak yapmak oldukça zahmetli olabilmektedir. Bu sebeple `adduser` isimli bir komut vardır. Ancak bu komut pek user friendly değildir. Bu sebeple daha user friendly olan `useradd` isimli ayrı bir komut vardır. User oluşturabilmek için root yetkisine sahip olmak gerekir. root yetkisine sahip olan bir user'a `sudoer` denir. sudoer olan bir user ile login olunduğunda `sudo` (super user do) isimli komut ile root şifresi de girilerek root yetkisi elde edilebilir. Eğer user sudoer değilse kesinlikle root yetkisine sahip işlemleri yapamaz.

**Anahtar Notlar:** Bazı lightweight sistemlerde kurulum sırasında root kullanıcısına ilişkin bilgiler sorulmaz. Tipik olarak `Ubuntu` ve `Mint` dağıtımları bu şekildedir. Bu sistemler kurulurken belirlenen ilk user sudoer yapılır ve parolası aynı zamanda root kullanıcısının da parolası olur.

`useradd` için örnek bir kullanım aşağıdaki gibidir:

```
sudo useradd -m bekir -s /bin/bash -d /home/bekir
```

Burada bekir isimli bir kullanıcı yaratılmış, shell olarak /bin/bash verilmiş ve kullanıcı dizini olarak da /home/bekir olarak verilmiştir. Kullanıcı eklendikten sonra `passwd` programı ile kullanıcının şifresi de belirlenebilir. Şüphesiz `passwd` programı da `root` olarak çalıştırılmalıdır.

```
sudo passwd bekir
```

Benzer şekilde bu sistemlerde grup da oluşturulabilir. Bunun için de `addgroup` ve daha user friendly olan `groupadd` programları kullanılabilir. Grup oluşturma ve kullanıcıların gruplara eklenmesi gibi kavramlar projeler içerisinde kullanılacaktır.

##### İşletim Sistemlerinin Dosya Sistemleri

İçerisinde bilgilerin bulunduğu **ikincil belleklerdeki (secondary memory)** alanlara dosya (file) denir. Bu bilgiler **sektör (sector)** denilen okunabilen ve yazılabilen en küçük birimlerde tutulur. İşletim sistemleri bu organize edilmiş bilgileri dışarıya dosya kavramı olarak gösterirler. Aslında dosya mantıksal bir kavramdır. İşletim sistemlerinin bu organizasyonu yapan alt birimine **dosya sistemi (file system)** denir. Dosya sistemi Unix/Linux sistemlerinin adeta kalbi biçimindedir. Bu sistemlerde pek çok kavram dosya gibi ele alınır. Örneğin klasik dosyalar (regular file), dizinler (directories), borular (pipes), soketler (sockets) vb.

Bu sistemlerde bir çeşit `polymorphism` uygulanmıştır. Örneğin bir dosyaya yazma yaptığımızda dosyanın türüne göre yazma işlemi gerçekleşir. Yani gerçek anlamda bir dosyaya yazma olmayabilir. Polymorphic yaklaşım dolayısıyla Linux sistemlerinin dosya sistemine **sanal dosya sistemi (virtual file system)** de denilmektedir.
##### Unix/Linux Sistemlerinde Dosya Erişim Hakları

**Dosyaya erişim uygulamalar tarafından yapılır.**  Örneğin bir dosyanın içeriğini cat programı ile stdout'a göndermek istediğimizde `cat` programı dosyayı okumak için açar ve okuma işlemlerini yapar. Bu durumda cat programının bu dosyayı okumak için yetkisinin olması gerekir. İşletim sistemlerinde çalışan bir programa process denir. Unix/Linux sistemlerinde process'lere ilişkin bilgiler `ps` isimli bir komut (program) ile elde edilebilir.

Örneğin `ps -ef` biçiminde bir çalıştırma ile process'lere ilişkin detay bilgiler elde edilebilir. Bu sistemlerde her process'lerin id değerleri vardır. Bu id değeri sistem genelinde tekil (unique) olarak belirlenir. Process için ayrıca çalışma zamanında değişebilen (detayları önemsiz) `effective user id` ve `effective group id` denilen id değerleri de vardır. Bunun dışında `real user id` ve `real group id` denilen id değerleri de bulunur. Bu sistemlerde bir dosyanın da bir user id'si ve bir group id'si bulunur. Dosyalar için effective veya gerçek id gibi kavramlar yoktur. Bir dosyanın erişim hakları, user ve group id vb bilgileri `ls` isimli bir program ile elde dilebilir. Örneğin `ls -l` biçiminde çalıştırıldığında bulununan directory'nin içerisindeki tüm dosyalar çeşitli bilgileri ile birlikte listelenir:

```
crw-r--r--  1 root      root     10, 235 Aug 24 14:39 autofs
drwxr-xr-x  2 root      root         420 Aug 30 13:11 block
drwxr-xr-x  2 root      root          80 Jul 26 20:01 bsg
crw-rw----  1 root      disk     10, 234 Aug 24 14:39 btrfs-control
drwxr-xr-x  3 root      root          60 Jul 26 20:01 bus
lrwxrwxrwx  1 root      root           3 Jul 26 20:01 cdrom -> sr0
drwxr-xr-x  2 root      root        3900 Aug 30 13:36 char
crw--w----  1 root      tty       5,   1 Aug 24 14:39 console
lrwxrwxrwx  1 root      root          11 Jul 26 20:01 core -> /proc/kcore
crw-------  1 root      root     10, 123 Aug 24 14:39 cpu_dma_latency
crw-------  1 root      root     10, 203 Jul 26 20:01 cuse
drwxr-xr-x  9 root      root         180 Aug 24 14:39 disk
drwxr-xr-x  2 root      root          80 Jan  1  1970 dma_heap
drwxr-xr-x  3 root      root         100 Jul 26 20:01 dri
crw-------  1 root      root     10, 125 Aug 24 14:39 ecryptfs
crw-rw----  1 root      video    29,   0 Aug 24 14:39 fb0
lrwxrwxrwx  1 root      root          13 Jul 26 20:01 fd -> /proc/self/fd
crw-rw-rw-  1 root      root      1,   7 Aug 24 14:39 full
crw-rw-rw-  1 root      root     10, 229 Aug 30 13:13 fuse
crw-------  1 root      root    237,   0 Aug 24 14:57 hidraw0
crw-------  1 root      root    237,   1 Aug 24 14:57 hidraw1
crw-------  1 root      root    237,   2 Aug 24 14:57 hidraw2

```


Burada `3.` ve `4.` sütunlar sırasıyla dosyanın user id'si ve grup id'sini belirtir. Aslında burada id'lerin değeri doğrudan yazmaz. Her kullanıcı ismine ve grup ismine karşılık birer id değeri verildiğini anımsayınız. **Dosyanın erişim hakları aslında dosya ile hangi işlemlerin yapılıp yapılmayacağını belirtir.** Bu anlamda yukarıdaki birinci sütunda dosyanın türü ve erişim hakları bilgisi bulunur. En soldaki bilgi dosyanın türünü belirtir. Bu bilgi `-` ise dosya norma (klasik) bir dosyadır `(regular file)`, `d` ise bir `dizin` belirtir, `p` ile bir `pipe` belirtir, `s` ise bir `soket` belirtir, `c` ise bir `chracter device` belirtir, `b` ise bir `block device` belirtir, `l` ise `symbolic link` belirtir. Burada normal dosya ve dizinler için erişim haklarını inceleyeceğiz. Birinci sütundaki dosya türünden sonra gelen 9 karakter üçerli üç gruba ayrılır. Bu üçerli gruplar `rwx` biçiminde oluşturulur. Eğer dosya için okuma hakkı varsa `r`, yazma hakkı varsa `w` ve çalıştırma (execute) hakkı varsa `x` yazılır. Hakkın olmaması durumunda `-` ile belirtilir. Buradaki ilk üçlü sahiplik `owner`, ikinci üçlü grup `group`, üçüncü üçlü ise diğerinin `others` haklarını temsil eder. Normal bir dosya için okuma hakkı dosyanın verilerini okuma hakkı anlamındadır. Örneğin `cat` process'inin bir dosyanın içeriğine erişmesi için  dosyanın `r` hakkına sahip olması gerekir. Dosya bir dizinse `r` hakkı o dizin içerisindeki dosya bilgilerinin elde edilmesi anlamındadır. Örneğin `ls` programının ilgili dizindeki dosya bilgilerini elde etmesi için o dizinin `ls` için `r` hakkı olması gerekir. Normal bir dosya için `w` hakkı dosyanın verileri üzerinde değişiklik yapma hakkıdır. Örneğin bir process'in bir dosyaya veri eklemesi için `w` hakkı olması gerekir. Bir dizin için `w` hakkı o dizin içerisinde olan bir dosyanın silinmesi veya yeni bir dosya eklenebilmesi hakkıdır. Normal bir dosya için `x` hakkı o dosyanın çalıştırılabilmesi (execute) hakkıdır. İşletim sistemi düzeyinde bir programın çalıştırılabilmesi için `x` hakkına sahip olması gerekir. Bir dosyaya erişirken kullanılan yol ifadesinde bulunan dizinlerin x hakkı yoksa o dizinlerden geçilemez. Örneğin yol ifadesi `/a/b/c/test.txt` biçimindeyse burada `test.txt` dosyasına erişmek için root, a, b ve c dizinlerinin x hakkına sahip olması gerekir. Aksi durumda erişilemez. Bu durumda bir dizin için r ve w hakkı olmayabilir. Ancak o dizinden geçiş yapılabilir.

Bu erişimler bir process için şu şekilde bakılarak elde edilir. Bir process bir dosyaya erişmek istediğinde process'in effective user id'si ile erişmek istediği dosyanın user id'si aynı ise dosyanın sahiplik hakları söz konusu olur, değilse process'in effective group id'si erişmek istediği dosyanın group id'si ile aynı ise grup hakları söz konusu olur, değilse diğerleri için olan hakları söz konusu olur.

Bir dosyanın erişim hakları tipik olarak `chmod` isimli bir program kullanılarak değiştirilebilir. Bu program kullanıcıya ait olmayan bir dosya için `root` olarak çalıştırılmalıdır. `chmod` komutu oldukça kapsamlıdır. `+w`, `+r`, `+x` seçenekleri ile ilgili erişim hakları tüm 3'erli gruplara verilebilir. Benzer şekilde `-w`, `-r`, `-x` seçeneği ile haklar silinebilir. Bu komutun önemli bir kullanımı da ilgili hakların `octal` sistemde değer verilerek kullanılmasıdır. Her bir 3'lü octal sistemde bir değer ile belirlenir. `chmod` komutuna sıfır ile birlikte 3 tane octal digit yazılarak erişim hakları belirlenir. Örneğin `test` isimli dosyanın erişim hakkının `rwxr-x--x` şekilde olması için `chmod` komutu şu şekilde kullanılabilir:

```
chmod 0751 test
```

Burada pek çok sistemde octal sayının başındaki sıfır yazılmayabilir:

```
chmod 751 test
```

**Anahtar Notlar:** Burada anlatılanların dışında pek çok detay bulunmaktadır. Programcı açısından tipik kullanımlar ele alınmıştır.

##### stdin, stdout ve stderr Dosyaları

Bir program çalıştırıldığında 3 tane dosya açılır: **Standard Input (stdin), Standard Output (stdout), Standard Error (stderr).** 

Java'da stdin, stdout ve stderr sırasıyla `System` sınıfının `in`, `out` ve `err` static referans veri elemanları ile temsil edilir. `in`, `InputStream` türünden, `out` ve `err`'de `PrinStream` türünden referans veri elemanlarıdır. Masaüstü işletim sistemlerinin hemen hepsinde default olarak `stdin` klavyeye, `stdout` ekrana, `stderr`'de `stout`'a yönlendirilmiştir. Bu dosyalar ayrıca program çalıştırılırken de yeniden yönlendirilebilir **(redirection)**. Hatta programlama yöntemiyle de yönlendirme yapılabilmektedir. Programlama yöntemiyle yapılabilen yönlendirme burada ele alınmayacaktır. Bu dosyalar yönlendirildiğinde artık bu dosyalar ile işlem yapan metotlar ona göre ilgili işlemini yaparlar. Örneğin `stdout` başka bir dosyaya yönlendirildiğinde* `System.out.println` metodu yazma işlemini yönlendirilen dosyaya yapar. Program çalıştırılırken yönlendirme işlemi **stdout** ve **stderr** için `>` ile, **stdin** için ise `<` karakteri kullanılarak yapılır. Bu kullanım biçimi modern işletim sistemlerinin bir çoğunda aynıdır. **stdout** için `>` biçiminde kullanılır. Bazı sistemlerde desteklenmeyebileceğinden, **stderr** için de `2>` biçiminde kullanılmalıdır. Örneğin bir program aşağıdaki gibi çalıştırılmış olsun:

```
java -jar .\Sample-1.0.0.jar < input.txt > output.txt 2> error.txt
```

Burada `stdin` `input.txt` dosyasına, `stdout` `output.txt` dosyasına, `stderr` de `error.txt` dosyasına yönlendirilmiştir.

**Peki stderr neden kullanılır?**

Tipik olarak uygulamalar çeşitli hata durumlarına karşılık mesajlarını `stderr`'ye basma eğilimindedir. Bu bir convention olarak düşünülebilir. Bu durumda örneğin, program çalıştırıldığında hatalı durumlara ilişkin mesajların takibi de yapılabilir.

Bir programın `stdout`'u başka bir programın `stdin`'i olabilir. Bu işlem bir çok işletim sisteminde aşağıdaki gibi boru `pipe` haberleşmesi kullanılarak yapılabilir:

```
java -jar RandomTextGeneratorApp-1.0.0.jar | java -jar LineReaderApp-1.0.0.jar
```

Burada `RandomNumberGenerator-11.0.0.jar` uygulamasının `stdout`'u, `NumberReader-11.0.0.jar` uygulamasının `stdin`'ine yönlendirilmiştir.

`003-DemoRedirectionApps` içerisindeki uygulamaları inceleyiniz.

##### Tarih Zaman İşlemleri

Programlamada tarih-zaman işlemleri oldukça önemlidir. JavaSE'de de tarih zaman işlemlerini yapan hazır sınıflar bulunur. Tarihsel süreç içerisinde JavaSE'de tarih-zaman işlemlerine ilişkin UDT'lerde ciddi değişiklikler yapılmıştır. Aslında tarih zaman işlemlerine ilişkin UDT'lerin etkin bir biçimde kullanımı Java 8 ile birlikte olmuştur.  Hatta Java'nın ilk yıllarında eklenen tarih-zaman sınıfları bir takım işlemleri doğru olarak yapamıyorlardı. Bu anlamda bu sınıfların pek çok elemanı şu an`deprecated` durumdadır. Bu sınıflardan sonra eklenen tarih-zamana ilişkin sınıflar işlemleri doğru olarak yapsalar da yaklaşım açısından problemlidir. Bu anlamda bu sınıfların elemanları `deprecated` olmamıştır. Ancak `Java 8` ile birlikte artık kullanımı gerekmemekte, hatta tavsiye edilmemektedir. `Java 8` *ile birlikte eklenen tarih-zaman türleri ile tarih-zaman işlemleri hem doğru hem de daha etkin bir biçimde yapılır duruma gelmiştir. Buna göre bir java programcısı için* `Java 8+` *ile geliştirilen bir projede (ya da kütüphanede) yeni nesil sınıfların kullanılması tercih edilmelidir. Programlamda tarih-zaman türlerine ilişkin genel olarak iki yaklaşım söz konusudur:*

- Tarih, zaman ve tarih-zaman olarak türleri **ayırmak**

- Tarih, zaman ve tarih-zaman olarak türleri **ayırmamak**

Bunlar birer yaklaşımdır ve iyi ya da kötü anlamda düşünülmemelidir. Dile ve teknolojiye göre programcı öğrenir ve ona göre kullanır.


`Java 1.0` *ile eklenen tarih-zaman işlemlerini yapan* `java.util.Date` *sınıfının pek çok elemanı* `Java 1.1` *ile birlikte* `deprecated` olmuştur. Bu sınıf ileride ele alacağımız veritabanı işlemlerinde kullanılan bazı sınıflara taban sınıf olduğundan belirli ölçüde bilinmesi gerekir. Aslında bu sınıfın deprecated olan metotları Java1.1 ile birlikte doğru çalışmamaktadır. Java 1.1 ile birlikte `Calendar` *ve ondan türetilmiş olan* `GregorianCalendar` isimli sınıflar tarih-zaman işlemlerinde kullanılmak üzere eklenmiştir. Bu sınıfların genel olarak tasarımları kötüdür. Bu 3 sınıf (`Date`, `Calendar` ve `GregorianCalendar`) tarih ve zaman kavramlarını ayırmaz. Yani tarih-zaman bir arada tutulur. Yalnızca tarih veya yalnızca zaman için programcı bu sınıfları ona göre kullanır. `Java 8` ile eklenen yeni nesil tarih-zaman türlerinde tarih, zaman ve tarih-zaman kavramları ayrı türler olarak temsil edilmiştir. Java 8 ile eklenen tarih-zaman sınıfları immutable'dır. `Date` ve `Calendar` *(dolayısıyla* `GregorianCalendar`) sınıfları **immutable** değildir.

`java.util.Date` sınıfını default ctor'u ile nesne yaratıldığında çalışılan sistemdeki tarih zaman bilgisi tutan `Date` nesnesi elde edilir. Bu sınıfın toString metodu tarih zamn bilgisinin belirli formattaki yazı karşılığına geri döner. Bu formate ilişkin detaylar gerekirse dokümanlardan incelenebilir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Date;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = new Date();  
  
        Console.writeLine(now);  
    }  
}
```

Date sınıfının getTime metodu `1 Ocak 1970 00:00:00.0 GMT` zamanından itibaren geçen milisaniye değerine geri döner. Ayrıca Date sınıfının long parametreli ctor'u aldığı milisaniye değerine ilişkin Date nesnesini yaratmakta kullanılır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Date;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = new Date();  
  
        Console.writeLine(now);  
        var ms = now.getTime();  
        Console.writeLine("Milliseconds:%d", ms);  
        var date = new Date(ms);  
  
        Console.writeLine(date);  
    }  
}
```

Calendar sınıfının getInstance metodunun parametresiz overload'u ile çalışılan sistemdeki o anki zaman elde edilebilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Calendar;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = Calendar.getInstance();  
  
        Console.writeLine(now);  
    }  
}
```

GregorianCalendar sınıfının default ctor'u ile çalışılan sistemdeki o anki zaman elde edilebilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.GregorianCalendar;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = new GregorianCalendar();  
  
        Console.writeLine(now);  
    }  
}
```

`Calendar` sınıfının **getter/accessor** ve **setter/mutator** elemanları (metotları) alışık olduğumuz şekilde her bileşen için ayrı olarak tasarlanmamıştır. set ve get metotları ilgili eleman ile işlem yapmak için o elemana **(field)** karşılık `int` türden değeri parametre olarak alırlar. Bu değerler `public static final` *olarak* `Calendar` sınıfında bildirilmiştir. Yani buradaki problem bu değerlerin kaç olduğunun anımsanması değil, bu metotların tasarımıdır. NYPT açısından bu tasarım çok kullanışlı değildir. `Calendar` sınıfı için ay bilgisi `[0, 11]` aralığındadır.

Aşağıdaki demo örneği inceleyiniz

 ```java
 package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.GregorianCalendar;  
import java.util.Calendar;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = new GregorianCalendar();  
  
        Console.writeLine("%02d/%02d/%04d %02d:%02d:%02d", now.get(Calendar.DAY_OF_MONTH), now.get(Calendar.MONTH) + 1,  
                now.get(Calendar.YEAR), now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), now.get(Calendar.SECOND));  
    }  
}
 ```

`GregorianCalendar` sınıfının tarih-zaman bileşenlerinin verilebildiği çeşitli ctor'ları vardır. Bu ctor'larda verilmeyen değerler sıfır alınır. Yani örneğin sadece yıl, ay ve gün ile yaratılan bir nesne için zaman geceyarısını (midnight) gösterir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.GregorianCalendar;  
import java.util.Calendar;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = new GregorianCalendar(2025, Calendar.NOVEMBER, 4);  
  
        Console.writeLine("%02d/%02d/%04d %02d:%02d:%02d", now.get(Calendar.DAY_OF_MONTH), now.get(Calendar.MONTH) + 1,  
                now.get(Calendar.YEAR), now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), now.get(Calendar.SECOND));  
    }  
}
```


`Calendar` sınıfının `getTimeInMillis` metodu **Epoch Time (01.01.1970 geceyarısı)** ile ilgili zaman arasındaki milisaniye sayısına geri döner. Bu değer `UTC` (Universal Time Clock) olarak elde edilir. Aşağıdaki demo örnekte yaşlar hesaplanmıştır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Calendar;  
import java.util.GregorianCalendar;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var staff1 = new Staff("Oğuz Karan", "12345678924", 10, 9, 1976);  
        var staff2 = new Staff("Atilla Karan", "12345678926", 22, 3, 1945);  
  
        Console.writeLine("Name:%s, Age:%f", staff1.getName(), staff1.getAge());  
        Console.writeLine("Name:%s, Age:%f", staff2.getName(), staff2.getAge());  
    }  
}  
  
class Staff {  
    private static final double DIVIDER = 1000. * 60 * 60 * 24 * 365;  
    private String m_name;  
    private String m_citizenId;  
    private Calendar m_birthDate;  
  
    public Staff(String name, String citizenId, int day, int month, int year)  
    {  
        m_name = name;  
        m_citizenId = citizenId;  
        m_birthDate = new GregorianCalendar(year, month - 1, day);  
    }  
  
    //...  
  
    public String getName()  
    {  
        return m_name;  
    }  
  
    public double getAge()  
    {  
        var now = new GregorianCalendar();  
  
        return (now.getTimeInMillis() - m_birthDate.getTimeInMillis()) / DIVIDER;  
    }  
}
```

Calendar (dolayısıyla `GregorianCalendar`) sınıfı tarih-zamana yönelik bileşenlerinin sınır değerlerini kontrol etmez. İlgili değerlere göre uygun tarihi hesaplar. Bu durumda tarih-zamanın geçersizlik durumu gerektiğinde programcı tarafından kontrol edilmelidir. Bu da `Calendar` sınıfının tasarım problemlerinden biridir. Aşağıdaki demo örneği inceleyiniz.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.GregorianCalendar;  
import java.util.Calendar;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = new GregorianCalendar(2025, -26, 567, 345, -78, -906);
  
        Console.writeLine("%02d/%02d/%04d %02d:%02d:%02d", now.get(Calendar.DAY_OF_MONTH), now.get(Calendar.MONTH) + 1,  
                now.get(Calendar.YEAR), now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), now.get(Calendar.SECOND));  
    }  
}
```

Calendar sınıfının `before` ve after metotları sırasıyla çağıran referansa ilişkin tarihin, parametresi ile aldığı tarihten önce ya da sonra olup olmadığını test eder. Duruma göre boolean türüne geri döner. Calendar sınıfının `compareTo` metodu iki tarih karşılaştırması yapılabilir. Bu metot

```java
r = a.compareTo(b)
```

çağrısı için:

1. a tarihi b tarihinden önce geliyorsa <=> r < 0
2. a tarihi b tarihinden sonra geliyorsa <=> r > 0
3. a tarihi b tarihi ile aynıysa <=> r == 0

biçiminde çalışır.

**Sınıf Çalışması:** Klavyeden gün, ay ve yıl bilgileri ile alınan doğum tarihine göre aşağıdaki mesajlardan birini yazdıran programı yazınız

1. Doğum günü henüz gelmemişse, `Doğum gününüz şimdiden kutlu olsun. Yaşınız:49.13`
2. Doğum günü geçmişse, `Geçmiş doğum gününüz kutlu olsun. Yaşınız:49.13`
3. O gün doğum günü ise, `Doğum gününüz kutlu olsun. Yaşınız:49`


**Çözüm - 1:**
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Calendar;  
import java.util.GregorianCalendar;  
  
class Application {  
    private static void printStatus(int day, int month, int year)  
    {  
        var now = new GregorianCalendar();  
        var today = new GregorianCalendar(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));  
        var birthDate = new GregorianCalendar(year, month - 1, day);  
        var birthDay = new GregorianCalendar(today.get(GregorianCalendar.YEAR), month - 1, day);  
        var age = (today.getTimeInMillis() - birthDate.getTimeInMillis()) / (1000. * 60 * 60 * 24 * 365);  
  
        if (today.before(birthDay))  
            Console.writeLine("Doğum gününüz şimdiden kutlu olsun. Yaşınız:%.2f", age);  
        else if (today.after(birthDay))  
            Console.writeLine("Geçmiş doğum gününüz kutlu olsun. Yaşınız:%.2f", age);  
        else  
            Console.writeLine("Doğum gününüz kutlu olsun. Yaşınız:%.0f", age);  
    }  
  
    public static void run(String[] args)  
    {  
        var day = Console.readInt("Gün?");  
        var month = Console.readInt("Ay?");  
        var year = Console.readInt("Yıl?");  
  
        printStatus(day, month, year);  
    }  
}
```

**Çözüm - 2:**
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Calendar;  
import java.util.GregorianCalendar;  
  
class Application {  
    private static void printStatus(int day, int month, int year)  
    {  
        var now = new GregorianCalendar();  
        var today = new GregorianCalendar(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));  
        var birthDate = new GregorianCalendar(year, month - 1, day);  
        var birthDay = new GregorianCalendar(today.get(GregorianCalendar.YEAR), month - 1, day);  
        var age = (today.getTimeInMillis() - birthDate.getTimeInMillis()) / (1000. * 60 * 60 * 24 * 365);  
  
        var res = today.compareTo(birthDay);  
  
        if (res < 0)  
            Console.writeLine("Doğum gününüz şimdiden kutlu olsun. Yaşınız:%.2f", age);  
        else if (res > 0)  
            Console.writeLine("Geçmiş doğum gününüz kutlu olsun. Yaşınız:%.2f", age);  
        else  
            Console.writeLine("Doğum gününüz kutlu olsun. Yaşınız:%.0f", age);  
    }  
  
    public static void run(String[] args)  
    {  
        var day = Console.readInt("Gün?");  
        var month = Console.readInt("Ay?");  
        var year = Console.readInt("Yıl?");  
  
        printStatus(day, month, year);  
    }  
}
```

Calendar sınıfının `getActualMaximum` ve `getActualMinimum` metotları ile verilen field değerine ilişkin en büyük değer ve en küçük değer elde edilebilir

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Calendar;  
import java.util.GregorianCalendar;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var expiryMonth = Console.readInt("Input expiry month:");  
            var expiryYear = Console.readInt("Input expiry year:");  
            var expiryDate = new GregorianCalendar(expiryYear, expiryMonth - 1, 1);  
  
            expiryDate.set(Calendar.DAY_OF_MONTH, expiryDate.getActualMaximum(Calendar.DAY_OF_MONTH));  
  
            Console.writeLine(expiryDate);  
              
            Console.writeLine(new GregorianCalendar().after(expiryDate) ? "Card expired" : "Card is available");  
        }  
    }  
}
```

**Sınıf Çalışması:** Klavyeden gün, ay ve yıl bilgileri ile alınan doğum tarihine göre aşağıdaki mesajlardan birini yazdıran programı yazınız

1. Doğum günü henüz gelmemişse, `Doğum gününüz şimdiden kutlu olsun. Yaşınız:49.13`
2. Doğum günü geçmişse, `Geçmiş doğum gününüz kutlu olsun. Yaşınız:49.13`
3. O gün doğum günü ise, `Doğum gününüz kutlu olsun. Yaşınız:49`


**Çözüm - 1:**
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.datetime.DateTime;  
  
class Application {  
    private static void printStatus(int day, int month, int year)  
    {  
        var today = DateTime.today();  
        var birthDate = DateTime.of(day, month, year);  
        var birthDay = birthDate.withYear(today.getYear());  
        var age = (today.getTimeInMillis() - birthDate.getTimeInMillis()) / (1000. * 60 * 60 * 24 * 365);  
  
        if (today.isBefore(birthDay))  
            Console.writeLine("Doğum gününüz şimdiden kutlu olsun. Yaşınız:%.2f", age);  
        else if (today.isAfter(birthDay))  
            Console.writeLine("Geçmiş doğum gününüz kutlu olsun. Yaşınız:%.2f", age);  
        else  
            Console.writeLine("Doğum gününüz kutlu olsun. Yaşınız:%.0f", age);  
    }  
  
    public static void run(String[] args)  
    {  
        var day = Console.readInt("Gün?");  
        var month = Console.readInt("Ay?");  
        var year = Console.readInt("Yıl?");  
  
        printStatus(day, month, year);  
    }  
}
```

**Çözüm - 2:**
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.datetime.DateTime;  
  
class Application {  
    private static void printStatus(int day, int month, int year)  
    {  
        var today = DateTime.today();  
        var birthDate = DateTime.of(day, month, year);  
        var birthDay = birthDate.withYear(today.getYear());  
        var age = (today.getTimeInMillis() - birthDate.getTimeInMillis()) / (1000. * 60 * 60 * 24 * 365);  
  
        var res = today.compareTo(birthDay);  
  
        if (res < 0)  
            Console.writeLine("Doğum gününüz şimdiden kutlu olsun. Yaşınız:%.2f", age);  
        else if (res > 0)  
            Console.writeLine("Geçmiş doğum gününüz kutlu olsun. Yaşınız:%.2f", age);  
        else  
            Console.writeLine("Doğum gününüz kutlu olsun. Yaşınız:%.0f", age);  
    }  
  
    public static void run(String[] args)  
    {  
        var day = Console.readInt("Gün?");  
        var month = Console.readInt("Ay?");  
        var year = Console.readInt("Yıl?");  
  
        printStatus(day, month, year);  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.datetime.DateTime;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var expiryMonth = Console.readInt("Input expiry month:");  
            var expiryYear = Console.readInt("Input expiry year:");  
            var expiryDate = DateTime.of(1, expiryMonth, expiryYear);  
  
            expiryDate = expiryDate.withDay(expiryDate.getEndOfMonth());  
  
            Console.writeLine(expiryDate);  
  
            Console.writeLine(DateTime.now().isAfter(expiryDate) ? "Card expired" : "Card is available");  
        }  
    }  
}
```

`Java 8` ile eklenen `LocalDate`, `LocalTime` ve `LocalDateTime` sınıflarının ctor'ları **private** olarak bildirilmiştir. Bu sınıflar ile nesne yaratmak için `of` **factory** metotları kullanılır. `LocalDate` ve `LocalDateTime` sınıfları için ay bilgisi 1 değerinden başlayacak şekilde verilir. Ayrıca yine bu sınıflarla birlikte eklenen `Month` enum sınıfı ile de ay bilgisi verilebilir veya elde edilebilir. Bu sınıfların ilgili tarih-zaman değerlerine ilişkin **accessor/getter** metotları ayrıdır. Bu sınıflar immutable olduğundan veri elemanlarının değiştirilmesi ile ilgili işlem yapan metotlar yeni bir nesne referansına dönerler. Bu sınıflar nano-saniye mertebesinde değer tutabilirler. Bu sınıfların `toString` *metotları* `ISO-8601` standardına göre formatlı bir yazıya geri döner. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.LocalDateTime;  
import java.time.LocalTime;  
import java.time.Month;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var date = LocalDate.of(2025, Month.NOVEMBER, 6);  
        var time = LocalTime.of(20, 13, 45, 567);  
        var dateTime1 = LocalDateTime.of(2025, Month.NOVEMBER, 6, 20, 13, 45, 567);  
        var dateTime2 = LocalDateTime.of(date, time);  
  
        Console.writeLine(date);  
        Console.writeLine(time);  
        Console.writeLine(dateTime1);  
        Console.writeLine(dateTime2);  
    }  
}
```

Bu sınıfların `now` metotları çalışılan sistemin o anki tarih-zaman bilgisine ilişkin nesnenin referansına döner. Bu sınıfların `plusXXX` ve `minusXXX` metotları ile ilgili zamana çeşitli birimlerde (gün, ay yıl, saat vb) değerler eklenebilir ya da çıkartılabilir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.LocalDateTime;  
import java.time.LocalTime;  
import java.time.Month;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = LocalDateTime.now();  
        var today = LocalDate.now();  
        var currentTime = LocalTime.now();  
  
        Console.writeLine(now);  
        Console.writeLine(today);  
        Console.writeLine(currentTime);  
  
        var dateTime = now.plusWeeks(3).plusDays(1).minusHours(4);  
        var date = today.minusMonths(2).minusDays(2);  
        var time = currentTime.minusHours(3).plusSeconds(75);  
  
        Console.writeLine(dateTime);  
        Console.writeLine(date);  
        Console.writeLine(time);  
    }  
}
```

Yine `withXXX` metotları ile herhangi bir bileşenin değişmiş olduğu yeni nesne referansı elde edilebilir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var today = LocalDate.now();  
  
        Console.writeLine(today);  
  
        var date = today.withYear(2024).withDayOfMonth(10);  
  
        Console.writeLine(date);  
    }  
}
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.Month;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var date = LocalDate.of(2025, Month.MARCH, 2);  
  
        Console.writeLine(date.getDayOfWeek());  
        date = date.withYear(2024).withDayOfYear(61);  
        Console.writeLine(date);  
    }  
}
```

Bu sınıflar tarih-zaman geçerlilik kontrolünü yaparlar ve herhangi bir geçersiz tarih-zaman durumunda `DateTimeException` nesnesi fırlatırlar. 


```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.DateTimeException;  
import java.time.LocalDate;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var day = Console.readInt("Input day:");  
        var month = Console.readInt("Input month:");  
        var year = Console.readInt("Input year:");  
  
        try {  
            var date = LocalDate.of(year, month, day);  
  
            Console.writeLine(date);  
        }  
        catch (DateTimeException e) {  
            Console.Error.writeLine("Invalid date format:%s", e.getMessage());  
        }  
    }  
}
```

`LocalDate` sınıfının `atTime` ve `LocalTime` sınıfının `atDate` metotları ilgili bilgilerden oluşan `LocalDateTime` nesnesinin referansına geri dönerler. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.LocalTime;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var currentTime = LocalTime.now();  
        var today = LocalDate.now();  
        var now1 = currentTime.atDate(today);  
        var now2 = today.atTime(currentTime);  
  
        Console.writeLine(currentTime);  
        Console.writeLine(today);  
        Console.writeLine(now1);  
        Console.writeLine(now2);  
    }  
}
```

`LocalDateTime` sınıfının `toLocalDate` ve `toLocalTime` metotları ile ilgili bilgilerden oluşan sırasıyla `LocalDate` ve `LocalTime` referansları elde edilebilir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDateTime;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var now = LocalDateTime.now();  
        var date = now.toLocalDate();  
        var time = now.toLocalTime();  
  
        Console.writeLine(now);  
        Console.writeLine(date);  
        Console.writeLine(time);  
    }  
}
```

Belirli bir tarih aralığında geçen zamanın hesaplanabilmesi için `ChronoUnit` enum sınıfı kullanılır. Bu sınıfın `between` metodu ile iki tarih, zaman ya da tarih-zaman bilgisi istenilen birimde elde edilebilir. Aşağıdaki demo örnekte `6 Şubat 2023 saat 04:02:00` da gerçekleşen depremden günümüze kadar geçen zaman çeşitli birimlerde hesaplanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDateTime;  
import java.time.Month;  
import java.time.temporal.ChronoUnit;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var earthquakeDateTime = LocalDateTime.of(2023, Month.FEBRUARY, 6, 4, 2);  
        var now = LocalDateTime.now();  
        var days = ChronoUnit.DAYS.between(earthquakeDateTime, now);  
        var totalYears = days / 365.;  
        var hours = ChronoUnit.HOURS.between(earthquakeDateTime, now);  
        var weeks = ChronoUnit.WEEKS.between(earthquakeDateTime, now);  
  
        Console.writeLine("Days:%s", days);  
        Console.writeLine("Total Years:%s", totalYears);  
        Console.writeLine("Hours:%s", hours);  
        Console.writeLine("weeks:%s", weeks);  
    }  
}
```


Bu sınıfların karşılaştırma işlemlerinde kullanılan `isAfter, isBefore ve compareTo` metotları vardır.

**Sınıf Çalışması:** Klavyeden gün, ay ve yıl bilgileri ile alınan doğum tarihine göre aşağıdaki mesajlardan birini yazdıran programı yazınız

1. Doğum günü henüz gelmemişse, `Doğum gününüz şimdiden kutlu olsun. Yaşınız:49.13`
2. Doğum günü geçmişse, `Geçmiş doğum gününüz kutlu olsun. Yaşınız:49.13`
3. O gün doğum günü ise, `Doğum gününüz kutlu olsun. Yaşınız:49`


**Çözüm - 1:**
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.temporal.ChronoUnit;  
  
class Application {  
    private static void printStatus(int day, int month, int year)  
    {  
        var today = LocalDate.now();  
        var birthDate = LocalDate.of(year, month, day);  
        var birthDay = birthDate.withYear(today.getYear());  
        var age = ChronoUnit.DAYS.between(birthDate, today) / 365.;  
  
        if (today.isBefore(birthDay))  
            Console.writeLine("Doğum gününüz şimdiden kutlu olsun. Yaşınız:%.2f", age);  
        else if (today.isAfter(birthDay))  
            Console.writeLine("Geçmiş doğum gününüz kutlu olsun. Yaşınız:%.2f", age);  
        else  
            Console.writeLine("Doğum gününüz kutlu olsun. Yaşınız:%.0f", age);  
    }  
  
    public static void run(String[] args)  
    {  
        var day = Console.readInt("Gün?");  
        var month = Console.readInt("Ay?");  
        var year = Console.readInt("Yıl?");  
  
        printStatus(day, month, year);  
    }  
}
```

**Çözüm - 2:**
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.temporal.ChronoUnit;  
  
class Application {  
    private static void printStatus(int day, int month, int year)  
    {  
        var today = LocalDate.now();  
        var birthDate = LocalDate.of(year, month, day);  
        var birthDay = birthDate.withYear(today.getYear());  
        var age = ChronoUnit.DAYS.between(birthDate, today) / 365.;  
        var res = today.compareTo(birthDay);  
  
        if (res < 0)  
            Console.writeLine("Doğum gününüz şimdiden kutlu olsun. Yaşınız:%.2f", age);  
        else if (res > 0)  
            Console.writeLine("Geçmiş doğum gününüz kutlu olsun. Yaşınız:%.2f", age);  
        else  
            Console.writeLine("Doğum gününüz kutlu olsun. Yaşınız:%.0f", age);  
    }  
  
    public static void run(String[] args)  
    {  
        var day = Console.readInt("Gün?");  
        var month = Console.readInt("Ay?");  
        var year = Console.readInt("Yıl?");  
  
        printStatus(day, month, year);  
    }  
}
```

`DateTimeFormatter` sınıfı ile formatlama yapılabilir. Bu sınıfın static `ofPattern` metoduna özel karakterlerden oluşan bir pattern verilerek formatlama yapılır. Bu sınıfın format metodu ile, ilgili tarih, zaman ya da tarih-zaman bilgisinden ilgili formatta yazı karşılığı elde edilebilir. Pattern'e ilişkin özel karakterler [DataTimeFormatter](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/format/DateTimeFormatter.html) dokümantasyonundan elde edilebilir. 

`LocalDate, LocalTime, LocalDateTime` sınıflarının `parse` metotları ile yazıdan ilgili nesne elde edilebilir. parse metotları yazının geçersiz olması durumunda `DataTimeParseException` nesnesi fırlatırlar.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDateTime;  
import java.time.format.DateTimeFormatter;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm-s-n");  
        var now = LocalDateTime.now();  
  
        Console.writeLine(now);  
        Console.writeLine(now.format(formatter));  
    }  
}
```


```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.time.format.DateTimeParseException;  
  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            var formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");  
            var date = LocalDate.parse(Console.readLine("Input date text"), formatter);  
  
            Console.writeLine(date);  
        }  
        catch (DateTimeParseException e) {  
            Console.Error.writeLine("Invalid format for date");  
        }  
    }  
}
```

Bir tarihe ilişkin ayın son günü çeşitli şekillerde bulunabilir. Aşağıdaki demo örnekte `***` ile belirtilen çağrı içlerinde en az maliyetli olandır. lengthOfMonth metodu ile ilgili tarihe ilişkin son günün değeri elde edilebilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.temporal.TemporalAdjusters;  
  
class Application {  
    public static void run(String [] args)  
    {  
        var today  = LocalDate.now();  
        var endOfMonth1 = today.withDayOfMonth(1).plusMonths(1).minusDays(1);  
        var endOfMonth2 = today.with(TemporalAdjusters.lastDayOfMonth());  
        var endOfMonth3 = today.withDayOfMonth(today.lengthOfMonth());  //***
  
        Console.writeLine(endOfMonth1);  
        Console.writeLine(endOfMonth2);  
        Console.writeLine(endOfMonth3);  
    }  
}
```


Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.datetime.DateTime;  
  
import java.time.LocalDate;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var expiryMonth = Console.readInt("Input expiry month:");  
            var expiryYear = Console.readInt("Input expiry year:");  
            var expiryDate = LocalDate.of(expiryYear, expiryMonth, 1);  
  
            expiryDate = expiryDate.withDayOfMonth(expiryDate.lengthOfMonth());  
  
            Console.writeLine(expiryDate);  
  
            Console.writeLine(LocalDate.now().isAfter(expiryDate) ? "Card expired" : "Card is available");  
        }  
    }  
}
```

Elimizde yıl ve ay bilgisi varsa `YearMonth` sınıfı ile ayın son günü elde edilebilir.

Yukarıdaki demo örnek aşağıdaki gibi de yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDate;  
import java.time.YearMonth;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var expiryMonth = Console.readInt("Input expiry month:");  
            var expiryYear = Console.readInt("Input expiry year:");  
            var expiryDate = YearMonth.of(expiryYear, expiryMonth).atEndOfMonth();  
  
            Console.writeLine(expiryDate);  
            Console.writeLine(LocalDate.now().isAfter(expiryDate) ? "Card expired" : "Card is available");  
        }  
    }  
}
```

##### API, Library ve Framework Kavramları

Bu kavramlar için net birer tanım yoktur ancak burada pek çok programcı açısından kabul edilen betimlemeleri üzerinde durulacaktır. Bu kavramlar bazı geliştirmeler açısından birbirine çok yakın olabilmektedir. Hatta bazı durumlarda bir geliştirmenin hangisi olduğu konusunda görüş ayrılıkları da olabilir.

**API (Application Programming Interface):** Bir yazılım sisteminde uygulama programcısının doğrudan erişebileceği veya çağırabileceği, o sistem ile uygulama programcısı arasında köprü oluşturan metot, sınıfı ya da çeşitli formatlardaki bilgilere denir. API oldukça elastik bir terimdir. Hangi metotlara API denebileceği tartışmaya açıktır ancak genel olarak söylemek gerekirse, uygulama programcısını ilgili sistem ile işlemler yaparken detaylardan soyutlayan sınıf, metot ya da çeşitli formatlardaki bilgiler anlaşılır. Örneğin, `Java API`dendiğinde Java sınıfları ve metotlar anlaşılır. Yine örneğin `Java 8 Date Time API` dendiğinde Java 8 ile eklenen tarih-zaman türleri ve metotları anlaşılır.. Yine örneğin Merkez Bankası'ından o anki döviz kuru bilgilerini elde edebilmek için erişilen ve yanıt olarak elde edilen bilgilerin tamamına API denilebilir. Yine örneğin, `Windows API` dendiğinde Windows işletim sisteminde temel işlemler yapmak için kullanılan aşağı seviyeli fonksiyonlar anlaşılır.

**Kütüphane (library) ve Framework:** Bu kavramların sınırları tam belli değildir. Değişik kaynaklarda değişik biçimlerde sınırlar çizilebilmektedir ancak bir sisteme framework diyebilmek için aşağıdaki iki özelliğin bulunması yönünde bir eğilim vardır:

1. Karmaşıklığın kullanıcıya daha basit gösterilmesi ve detayların yani yük oluşturan kısımların kullanıcının üzerinden alınmasıdır
2. Kod akışının ele geçirilmesi (yani yönetilmesi) ve duruma göre programcıya belli zamanlarda verilmesi. Buna genel olarak **Inversion of Control (IOC)** de denilmektedir.

Kütüphanelerde arka planda bir takım işlemler kullanıcılar için yapılır. Akışın ele geçirilmesi gibi bir amaç yoktur. Kütüphanelerde program akışı kullanıcıdadır. Programcı isterse kütüphaneye ilişkin sınıfları ve metotları kullanabilir. Şüphesiz kütüphane içerisindeki bu sınıflar ve metotlar yararlı bir takım işlemler yaparlar. Şüphesiz pek çok framework aynı zamanda birden fazla kütüphaneye ve API'lere sahiptir. Bazı durumlarda o sistemin bir framework mü ya da bir kütüphane mi olduğu konusunda tereddütler olabilir. 
##### Nested Types

Java'da iç içe tür bildirimleri (nested types/nested type declarations) yapılabilir. Örneğin, sınıf içerisinde sınıf bildirimi, sınıf içersinde enum class bildirimi, sınıf içerisinde interface bildirimi vb. Bu bölümde iç içe sınıf bildirimleri ele alınacaktır. Diğer bildirimler iç içe sınıf bildirimlerine göre daha az detaylıdır. İç içe sınıf bildirimleri şunlardır: **local classes, nested classes, inner classes, anonymous classes, lambda expressions (since Java 8), method reference (Since Java 8).** 

Herhangi bir user type type (UDT) içerisinde bildirilmemiş UDT'lere **top level types** denir. Bu anlamda hiç bir UDT içerinde bildirilmemiş sınıflara **top level classes** denir. 

**Soru:** Aşağıdaki demo sınıfı, int türden yeni bir yetenek (ability) eklendiğinde `abilityTotal` ve `abilityAverage` metotları değiştirilmek zorunda kalmayacak şekilde güncelleyiniz

```java  
class Fighter {  
    private String m_name;  
    private int m_health;  
    private int m_strength;  
    private int m_agility;  
  
    public Fighter(String name)  
    {  
        m_name = name;  
    }  
  
    public String getName()  
    {  
        return m_name;  
    }  
  
    public void setName(String name)  
    {  
        m_name = name;  
    }  
  
    public int getHealth()  
    {  
        return m_health;  
    }  
  
    public void setHealth(int health)  
    {  
        m_health = health;  
    }  
  
    public int getStrength()  
    {  
        return m_strength;  
    }  
  
    public void setStrength(int strength)  
    {  
        m_strength = strength;  
    }  
  
    public int getAgility()  
    {  
        return m_agility;  
    }  
  
    public void setAgility(int agility)  
    {  
        m_agility = agility;  
    }  
  
    public int abilityTotal()  
    {  
        return m_health + m_strength + m_agility;  
    }  
  
    public double abilityAverage()  
    {  
        return abilityTotal() / 3.;  
    }  
  
    //...  
}
```

**Çözüm 1**

```java
class Fighter {  
    private static final int COUNT = 4;  
    private String m_name;  
    private final int [] m_abilities;  
  
    public Fighter(String name)  
    {  
        m_name = name;  
        m_abilities = new int[COUNT];  
    }  
  
    public String getName()  
    {  
        return m_name;  
    }  
  
    public void setName(String name)  
    {  
        m_name = name;  
    }  
  
    public int getHealth()  
    {  
        return m_abilities[0];  
    }  
  
    public void setHealth(int health)  
    {  
        m_abilities[0] = health;  
    }  
  
    public int getStrength()  
    {  
        return m_abilities[1];  
  
    }  
  
    public void setStrength(int strength)  
    {  
        m_abilities[1] = strength;  
    }  
  
    public int getAgility()  
    {  
        return m_abilities[2];  
    }  
  
    public void setAgility(int agility)  
    {  
        m_abilities[2] = agility;  
    }  
    public int getSpeed()  
    {  
        return m_abilities[3];  
    }  
  
    public void setSpeed(int speed)  
    {  
        m_abilities[3] = speed;  
    }  
  
    public int abilityTotal()  
    {  
        return (int)ArrayUtil.sum(m_abilities);  
    }  
  
    public double abilityAverage()  
    {  
        return abilityTotal() / (double)m_abilities.length;  
    }  
  
    //...  
}
```

**Çözüm 2:**

```java
class Fighter {  
    private String m_name;  
    private final int [] m_abilities;  
    private enum ABILITY {HEALTH, STRENGTH, AGILITY, SPEED, COUNT}  
  
    public Fighter(String name)  
    {  
        m_name = name;  
        m_abilities = new int[ABILITY.COUNT.ordinal()];  
    }  
  
    public String getName()  
    {  
        return m_name;  
    }  
  
    public void setName(String name)  
    {  
        m_name = name;  
    }  
  
    public int getHealth()  
    {  
        return m_abilities[ABILITY.HEALTH.ordinal()];  
    }  
  
    public void setHealth(int health)  
    {  
        m_abilities[ABILITY.HEALTH.ordinal()] = health;  
    }  
  
    public int getStrength()  
    {  
        return m_abilities[ABILITY.STRENGTH.ordinal()];  
  
    }  
  
    public void setStrength(int strength)  
    {  
        m_abilities[ABILITY.STRENGTH.ordinal()] = strength;  
    }  
  
    public int getAgility()  
    {  
        return m_abilities[ABILITY.AGILITY.ordinal()];  
    }  
  
    public void setAgility(int agility)  
    {  
        m_abilities[ABILITY.AGILITY.ordinal()] = agility;  
    }  
  
    public int getSpeed()  
    {  
        return m_abilities[ABILITY.SPEED.ordinal()];  
    }  
  
    public void setSpeed(int speed)  
    {  
        m_abilities[ABILITY.SPEED.ordinal()] = speed;  
    }  
  
    public int abilityTotal()  
    {  
        return (int)ArrayUtil.sum(m_abilities);  
    }  
  
    public double abilityAverage()  
    {  
        return abilityTotal() / (double)m_abilities.length;  
    }  
  
    //...  
}
```

###### Local Classes

Bir blok içerisinde bildirilen sınıflara **local classes** denir. Local classes pratikte çok kullanılmaz. Birim testi araçları yaygınlaşmadan önce test işlemlerinde kullanılırdı. **Burada yerel sınıfları özellikle ileride ele alacağımız diğer nested type'larda da önemli olacak olan bir takım kavramları daha kolay öğrenmek için öğreneceğiz.** Yerel sınıfların ara kod isimlendirmesinin Java derleyicisi açısından genel biçimi şu şekildedir:

```
<top level tür ismi>$<n><yerel sınıf ismi>
```

Burada top level tür ismi yerel sınıfın bildirildiği bloğun ait olduğu sınıftır. n değeri ise soldan sağa ve yukarıdan aşağıya olmak üzere bildirilen yerel sınıf numarasıdır. 

Aşağıdaki demo örnekte sınıflara ilişkin byte code'ların dosya isimleri aşağıdaki gibidir:

```
Applicatiom.class
Sample.class
Application$1Sample.class
Application$2Sample.class
Application$1Mample.class
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        class Sample {  
            //...  
            public void foo()  
            {  
                Console.writeLine("Application$1Sample.foo");  
            }  
        }  
  
        var s = new Sample();  
  
        s.foo();  
    }  
  
    public static void doWork()  
    {  
        class Sample {  
            //...  
            public void foo()  
            {  
                //...  
            }  
        }  
  
        class Mample {  
            //...  
        }  
    }  
}  
  
class Sample {  
    //...  
  
    public void foo()  
    {  
        //...  
    }  
}
```

Yerel sınıfların static metotları da olabilir


```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        class Sample {  
            //...  
            public static void foo()  
            {  
                Console.writeLine("Application$1Sample.foo");  
            }  
        }  
  
        Sample.foo();  
    }  
}
```

Yerel bir sınıf içerisinde kendisinden önce bildirilmiş bir yerel değişken ya da bir parametre değişkeni kullanılabilir. Bu kavrama **capture** denir. Bu değişken static metotlar içerisinde kullanılamaz.

Aşağıdaki demo örnekte neden yerel sınıf kullanıldığına değil capture kavramına odaklanınız.

Örnekteki `DateUtil` yerel sınıfının üretilen byte code'u yaklaşık olarak aşağıdaki gibidir
```java
class Application$1DateUtil {
	private final int m_year;
	
	public Application$1DateUtil(int year)
	{
		m_year = year;
	}
	
	public boolean isLeapYear()  
	{  
		return m_year % 4 == 0 && m_year % 100 != 0 || m_year % 400 == 0;  
	}  
}
```

Örnekteki `DateUtil` yerel sınıfı türünden nesne yaratıldığında derleyici yaklaşık olarak aşağıdaki gibi bir kod üretir
```java
var util = new Application$1DateUtil(year);
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var year = Console.readInt("Input year:");  
  
        class DateUtil {  
            public boolean isLeapYear()  
            {  
                return year % 4 == 0 && year % 100 != 0 || year % 400 == 0;  
            }  
        }  
  
        var util = new DateUtil();  
        
        Console.writeLine(util.isLeapYear() ? "Leap year" : "Not a leap year");  
    }  
}
```

Yakalanan bir yerel değişken veya bir parametre değişkeninin değeri faaliyet alanı (scope) boyunca değiştirilemez. Bu tip değişkenlere **effectively final** değişkenler denir. Bu kavramın yakalamadaki karşılığı Java 8 ile dile eklenmiştir. Java 8'den önce yakalanan bir değişkenin final olarak bildirilmesi zorunluydu. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var year = Console.readInt("Input year:");  
  
        class DateUtil {  
            public boolean isLeapYear()  
            {  
                return year % 4 == 0 && year % 100 != 0 || year % 400 == 0;  
            }  
        }  
  
        var util = new DateUtil();  
        Console.writeLine(util.isLeapYear() ? "Leap year" : "Not a leap year");  
    }  
}
```

**Anahtar Notlar:** Capture kavramı ve yakalanan bir değişkenin effectively final olması yalnızca yerel sınıflara özgü değildir. Anonim sınıflar ve lambda ifadelerinde de kullanılan kavramlardır. Bu anlamda yakalama özellikleri (effectively final olması) anonim sınıflar ve lambda ifadelerinde de aynıdır.
###### Nested Classes

Bir sınıf içerisinde başka bir sınıfın static olarak bildirilmesine **nested class** denir. Bu bildirim ile aslında sınıfa static bir eleman (member) eklenmiş olur. Nested sınıfların ara kod isimlendirmesinin Java derleyicisi açısından genel biçimi şu şekildedir:

```
<top level tür ismi>$<nested sınıf ismi>
```

Aşağıdaki demo sınıflara ilişkin üretilen byte code dosya isimleri şu şekildedir:

```
A.class
A$B.class
A$B$X.class
A$C.class
A$D.class
A$E.class
```


```java
class A {  
    private static class B {  
        //...  
        class X {  
            //...  
        }  
    }  
  
    public static class C {  
        //...  
    }  
  
    protected static class D {  
        //...  
    }  
  
    static class E {  
        //...  
    }  
}
```


Nested bir sınıf static bir eleman olduğuna göre, sınıf dışından sınıf ismi nokta operatörü ile erişilebilir

Aşağıdak, demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        A.B.bar();  
        var b = new A.B();  
  
        b.foo();  
    }  
}  
  
class A {  
    public static class B {  
        //...  
  
        public void foo()  
        {  
            Console.writeLine("A.B.foo");  
        }  
  
        public static void bar()  
        {  
            Console.writeLine("A.B.bar");  
        }  
    }  
}
```

Nested bir sınıf içerisinde niteliksiz olarak kullanılan bir isim, niteliksiz isim arama (unqualified name lookup) genel kurallarına göre aranıyorsa ve sınıf içeriside doğrudan ya da dolaylı taban sınıfları da dahil bulunamıyorsa ait olduğu sınıf içerisinde de aranır. Bulunursa yine geçerlilik kontrolü yapılır. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        A.B.bar();  
    }  
}  
  
class A {  
    public static void foo()  
    {  
        Console.writeLine("A.foo");  
    }  
  
    public static class B {  
        //...  
        public static void bar()  
        {  
            Console.writeLine("A.B.bar");  
            foo();  
        }  
    }  
}
```

Aşağıdaki demo örnekte `***` ile belirtilen bar çağrısı ile metot kendi kendisini çağırmıştır (recursion).

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        A.B.bar();  
    }  
}  
  
class A {  
    public static void bar()  
    {  
        Console.writeLine("A.bar");  
    }  
  
    public static class B {  
        //...  
        public static void bar()  
        {  
            Console.writeLine("A.B.bar");  
            bar(); //***  
        }  
    }  
}
```

Aşağıdaki demo örnekte A sınıfının bar metodu nitelikli olarak çağrılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        A.B.bar();  
    }  
}  
  
class A {  
    public static void bar()  
    {  
        Console.writeLine("A.bar");  
    }  
  
    public static class B {  
        //...  
        public static void bar()  
        {  
            Console.writeLine("A.B.bar");  
            A.bar(); //***  
        }  
    }  
}
```

Nested sınıf kapsayan sınıfın private bölüme erişebilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        A.B.bar();  
    }  
}  
  
class A {  
    private static void bar()  
    {  
        Console.writeLine("A.bar");  
    }  
  
    public static class B {  
        //...  
        public static void bar()  
        {  
            Console.writeLine("A.B.bar");  
            A.bar(); //***  
        }  
    }  
}
```

Aşağıdaki demo örnekte fluent builder kalıbı (builder pattern with fluent pattern) kullanılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var s = new Sample.Builder()  
                .setX(23)  
                .setY("Ankara")  
                .setT(true)  
                .build();  
  
        Console.writeLine(s.getX());  
        Console.writeLine(s.getY().isEmpty() ? "Empty" : s.getY());  
        Console.writeLine("%s", s.getZ());  
        Console.writeLine(s.isT());  
    }  
}  
```

```java
public class Sample {  
    private int m_x;  
    private String m_y;  
    private float m_z;  
    private boolean m_t;  
  
    //...  
  
    public static class Builder {  
        private final Sample m_sample;  
  
        public Builder()  
        {  
            m_sample = new Sample(0, "", 0, false);  
        }  
  
        public Builder setX(int x)  
        {  
            m_sample.m_x = x;  
  
            return this;  
        }  
  
        public Builder setY(String y)  
        {  
            m_sample.m_y = y;  
  
            return this;  
        }  
  
        public Builder setZ(float z)  
        {  
            m_sample.m_z =z;  
  
            return this;  
        }  
  
        public Builder setT(boolean t)  
        {  
            m_sample.m_t = t;  
  
            return this;  
        }  
  
        public Sample build()  
        {  
            return m_sample;  
        }  
    }  
  
    private Sample(int x, String y, float z, boolean t)  
    {  
        m_x = x;  
        m_y = y;  
        m_z = z;  
        m_t = t;  
    }  
  
    public int getX()  
    {  
        return m_x;  
    }  
  
    public String getY()  
    {  
        return m_y;  
    }  
  
    public float getZ()  
    {  
        return m_z;  
    }  
  
    public boolean isT()  
    {  
        return m_t;  
    }  
}
```

Aşağıdaki Prompt sınıfını ve kullanımını inceleyiniz.
**Not:** Prompt sınıfının aşağıdaki yazımı en ilkel biçimidir. Daha ileri düzey kullanılabilecek şekilde yazılacaktır.

```java
package org.csystem.app;  
  
import org.csystem.prompt.Prompt;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var prompt = Prompt.Builder.builder()  
                    .setTitle("Alert")  
                    .setMessage("Save?")  
                    .setPositiveOption("Yes")  
                    .setNegativeOption("No")  
                    .setNeutralOption("Cancel")  
                    .build();  
  
            var option = prompt.show();  
  
            if (option == 'i')  
                break;  
        }  
    }  
}
```

```java
package org.csystem.prompt;  
  
import com.karandev.io.util.console.Console;  
  
public final class Prompt {  
    private final String [] m_values = {  
            PromptInfo.TITLE.defaultValue,  
            PromptInfo.MESSAGE.defaultValue,  
            PromptInfo.POSITIVE_OPTION.defaultValue,  
            PromptInfo.NEGATIVE_OPTION.defaultValue,  
            PromptInfo.NEUTRAL_OPTION.defaultValue,  
            PromptInfo.OPTION_MESSAGE.defaultValue  
    };  
  
    private enum PromptInfo {  
        TITLE(""),  
        MESSAGE(""),  
        POSITIVE_OPTION(""),  
        NEGATIVE_OPTION(""),  
        NEUTRAL_OPTION(""),  
        OPTION_MESSAGE("Option:");  
  
        final String defaultValue;  
  
        PromptInfo(String defaultValue)  
        {  
            this.defaultValue = defaultValue;  
        }  
    };  
  
    public static class Builder {  
        private final Prompt m_prompt;  
        private Builder()  
        {  
            m_prompt = new Prompt();  
        }  
  
        public Builder setTitle(String title)  
        {  
            m_prompt.m_values[PromptInfo.TITLE.ordinal()] = title;  
  
            return this;  
        }  
  
        public Builder setMessage(String message)  
        {  
            m_prompt.m_values[PromptInfo.MESSAGE.ordinal()] = message;  
  
            return this;  
        }  
  
        public Builder setPositiveOption(String option)  
        {  
            m_prompt.m_values[PromptInfo.POSITIVE_OPTION.ordinal()] = option;  
  
            return this;  
        }  
  
        public Builder setNegativeOption(String option)  
        {  
            m_prompt.m_values[PromptInfo.NEGATIVE_OPTION.ordinal()] = option;  
  
            return this;  
        }  
  
        public Builder setNeutralOption(String option)  
        {  
            m_prompt.m_values[PromptInfo.NEUTRAL_OPTION.ordinal()] = option;  
  
            return this;  
        }  
  
        public Builder setOptionMessage(String optionMessage)  
        {  
            m_prompt.m_values[PromptInfo.OPTION_MESSAGE.ordinal()] = optionMessage;  
  
            return this;  
        }  
  
        public static Builder builder()  
        {  
            return new Builder();  
        }  
  
        public Prompt build()  
        {  
            return m_prompt;  
        }  
    }  
  
    public char show()  
    {  
        if (m_values[PromptInfo.TITLE.ordinal()] != null && !m_values[PromptInfo.TITLE.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.TITLE.ordinal()]);  
  
        if (m_values[PromptInfo.MESSAGE.ordinal()] != null && !m_values[PromptInfo.MESSAGE.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.MESSAGE.ordinal()]);  
  
        if (m_values[PromptInfo.POSITIVE_OPTION.ordinal()] != null && !m_values[PromptInfo.POSITIVE_OPTION.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.POSITIVE_OPTION.ordinal()]);  
  
        if (m_values[PromptInfo.NEGATIVE_OPTION.ordinal()] != null && !m_values[PromptInfo.NEGATIVE_OPTION.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.NEGATIVE_OPTION.ordinal()]);  
  
        if (m_values[PromptInfo.NEUTRAL_OPTION.ordinal()] != null && !m_values[PromptInfo.NEUTRAL_OPTION.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.NEUTRAL_OPTION.ordinal()]);  
  
        if (m_values[PromptInfo.OPTION_MESSAGE.ordinal()] != null && !m_values[PromptInfo.OPTION_MESSAGE.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.OPTION_MESSAGE.ordinal()]);  
  
        return Console.readChar();  
    }  
}
```

###### Inner Classes

Inner sınıflar static anahtar sözcüğü ile bildirilmeyen iç sınıflardır. Yani sınıfın non-static bir elemanı durumundadır. Inner bir sınıf türünden nesnenin yaratılabilmesi için ait olduğu (yani içerisinde bulunduğu) sınıf türünden nesneye ihtiyaç vardır. Inner bir sınıf türünden nesne sınıf dışından new operatörü ile aşağıda genel biçimi verilen sentaks ile yaratılır:

```java
<ait olduğu sınıf türünden referans>.new <inner sınıf ismi>([argümanlar]);
```

Bu sentaksa göre ait olduğu sınıf türünden nesnenin yaratılmış olması gerekir. Inner bir sınıf türünden nesne ait olduğu sınıf içerisinde doğrudan `new` operatörü ile yaratılabilir.  Bu aslında `this.new` anlamına gelir. Inner sınıfların byte code'larına ilişkin isimlendirme nested sınıflar ile aynıdır.

Aşağıdaki demo örneği inceleyiniz. Örnekte `**` ile belirtilen deyimdeki B türünden nesne foo'nun çağrılmasında kullanılan referansın gösterdiği nesnenin yaratılmasında kullanılan A nesnesinin referansı ile yaratılmış olur.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = new A();  
        var b = a.new B();  
  
        b.foo();  
    }  
}  
  
class A {  
    public void tar()  
    {  
        var b = new B();  
  
        //...  
    }  
  
    public class B {  
        //...  
  
        public void foo()  
        {  
            Console.writeLine("A.B.foo");  
  
            var b = new B(); //** 
        }  
  
        public static void bar()  
        {  
            Console.writeLine("A.B.bar");  
        }  
    }  
}
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = new A(10);  
        var b = a.new B();  
  
        b.foo();  
    }  
}  
  
class A {  
    private int m_x;  
  
    public A(int x)  
    {  
        m_x = x;  
    }  
  
    public int getX()  
    {  
        return m_x;  
    }  
  
    //...  
  
    public class B {  
        //...  
  
        public void foo()  
        {  
            Console.writeLine("A.B.foo");  
  
            var b = new B();  
  
            b.bar();  
        }  
  
        public void bar()  
        {  
            Console.writeLine("m_x = %d", m_x);  
            Console.writeLine("A.B.bar");  
        }  
    }  
}
```


Aşağıdaki demo örnekte isim arama kuralları gereği aynı metot bulunacağından recursion oluşur. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = new A();  
        var b = a.new B();  
  
        b.foo();  
    }  
}  
  
class A {  
    //...  
  
    public void foo()  
    {  
        Console.writeLine("A.foo");  
    }  
  
    public class B {  
        //...  
  
        public void foo()  
        {  
            Console.writeLine("A.B.foo");  
            foo();  
        }  
    }  
}
```

Peki, yukarıdaki örnekte B sınıfının foo metodunda, metodu çağıran B türden referansın gösterdiği nesnenin yaratılmasında kullanılan A türden nesne için foo metodu nasıl çağrılacaktır? Bunun için **this expression** kullanılabilir. this expression'ın genel biçimi şu şekildedir:

```java
<sınıf ismi>.this
```

Bu sentaksın kullanıldığı yerde ilgili sınıfa ilişkin this'in metoda geçirilmiş olması gerekir. Bu durumda yukarıdaki örnekte this expression kullanılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = new A();  
        var b = a.new B();  
  
        b.foo();  
    }  
}  
  
class A {  
    //...  
  
    public void foo()  
    {  
        Console.writeLine("A.foo");  
    }  
  
    public class B {  
        //...  
  
        public void foo()  
        {  
            Console.writeLine("A.B.foo");  
            A.this.foo();  
        }  
    }  
}
```

Inner sınıflar da ait oldukları sınıfın private bölümüne erişebilirler. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = new A();  
        var b = a.new B();  
  
        b.foo();  
    }  
}  
  
class A {  
    //...  
  
    private void foo()  
    {  
        Console.writeLine("A.foo");  
    }  
  
    public class B {  
        //...  
  
        public void foo()  
        {  
            Console.writeLine("A.B.foo");  
            A.this.foo();  
        }  
    }  
}
```

Peki, inner bir sınıf byte code'a yazılırken nasıl implemente edilecektir? Aslında inner bir sınıfa, ait olduğu sınıf türünden bir veri elemanı eklenir. Inner sınıf türünden nesne yaratılırken o veri elemanı için ilgili adres geçilir. Bu da örneğin inner sınıfın her bir ctor'una ait olduğu sınıf türünden +1 tane parametre eklenerek yapılabilir. 

Aşağıdaki demo örnekte bulunan B sınıfının byte code'unun yaklaşık karşılığı aşağıdaki gibidir:


```java
class A$B {
	private final A m_a;
	//...
	public A$B(A a)
	{
		m_a = a;
	}
	
	public void foo()  
	{  
		Console.writeLine("A.B.foo");  
		m_a.foo();  
	}  
}
```

Örnekteki nesne yaratmanın byte code'unun yaklaşık karşılığı aşağıdaki gibidir:

```java
	var a = new A();  
    var b = new A$B(a);
  
    b.foo();  
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = new A();  
        var b = a.new B();  
  
        b.foo();  
    }  
}  
  
class A {  
    //...  
  
    public void foo()  
    {  
        Console.writeLine("A.foo");  
    }  
    
    public class B {  
        //...  
  
        public void foo()  
        {  
            Console.writeLine("A.B.foo");  
            A.this.foo();  
        }  
    }  
}
```

Aşağıdaki demo örnekte A sınıfının foo metodu içerisinde A'ya ait olan m_b referansına yaratılmış olan bir B nesnesinin adresi atanmıştır. Bu durumda B'de içsel olarak tutulan A türünden bir referans da olduğundan döngü içerisinde yaratılmış olan A nesnelerinin hiç bir tanesi yok edilemeyecektir. Bu durumda kullanılmayan hatta artık erişilemeyen nesneler kalacak ve **bellek sızıntısı (memory leak)** oluşacaktır. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var a = new A();  
  
            a.foo();  
  
            //...  
        }  
    }  
}  
  
  
class A {  
    private B m_b;  
  
    public void foo()  
    {  
        Console.writeLine("A.foo");  
        m_b = new B();  
  
        m_b.bar();  
    }  
  
    private class B {  
        public void bar()  
        {  
            Console.writeLine("B.bar");  
        }  
    }  
}
```

Yukarıdaki bellek sızıntısı probleminin pek çok çözümü mevcuttur. Inner class da kullanılarak aşağıdaki gibi bir çözüm yapılabilir. Şüphesiz bu özüm domain'e uygun olmayabilir. Bu durumda farklı şekilde çözümler yapılmalıdır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var a = new A();  
  
            a.foo();  
  
            //...  
        }  
    }  
}  
  
class A {  
    private B m_b;  
  
    public void foo()  
    {  
        Console.writeLine("A.foo");  
        m_b = new B();  
  
        m_b.bar();  
        m_b = null;  
    }  
  
    private class B {  
        public void bar()  
        {  
            Console.writeLine("B.bar");  
        }  
    }  
}
```


Aşağıdaki Prompt sınıfını ve kullanımını inceleyiniz.
**Not:** Prompt sınıfının aşağıdaki yazımı en ilkel biçimidir. Daha ileri düzey kullanılabilecek şekilde yazılacaktır.


```java
package org.csystem.app;  
  
import org.csystem.prompt.Prompt;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var prompt = Prompt.Builder.builder()  
                    .setTitle("Alert")  
                    .setMessage("Save?")  
                    .setPositiveOption("Yes")  
                    .setNegativeOption("No")  
                    .setNeutralOption("Cancel")  
                    .build();  
  
            var option = prompt.show();  
  
            if (option == 'i')  
                break;  
        }  
    }  
}
```

```java
package org.csystem.prompt;  
  
import com.karandev.io.util.console.Console;  
  
public final class Prompt {  
    private final String [] m_values = {  
            PromptInfo.TITLE.defaultValue,  
            PromptInfo.MESSAGE.defaultValue,  
            PromptInfo.POSITIVE_OPTION.defaultValue,  
            PromptInfo.NEGATIVE_OPTION.defaultValue,  
            PromptInfo.NEUTRAL_OPTION.defaultValue,  
            PromptInfo.OPTION_MESSAGE.defaultValue  
    };  
  
    private enum PromptInfo {  
        TITLE(""),  
        MESSAGE(""),  
        POSITIVE_OPTION(""),  
        NEGATIVE_OPTION(""),  
        NEUTRAL_OPTION(""),  
        OPTION_MESSAGE("Option:");  
  
        final String defaultValue;  
  
        PromptInfo(String defaultValue)  
        {  
            this.defaultValue = defaultValue;  
        }  
    };  
  
    public class Builder {  
        private Builder()  
        {  
        }  
  
        public Builder setTitle(String title)  
        {  
            m_values[PromptInfo.TITLE.ordinal()] = title;  
  
            return this;  
        }  
  
        public Builder setMessage(String message)  
        {  
            m_values[PromptInfo.MESSAGE.ordinal()] = message;  
  
            return this;  
        }  
  
        public Builder setPositiveOption(String option)  
        {  
            m_values[PromptInfo.POSITIVE_OPTION.ordinal()] = option;  
  
            return this;  
        }  
  
        public Builder setNegativeOption(String option)  
        {  
            m_values[PromptInfo.NEGATIVE_OPTION.ordinal()] = option;  
  
            return this;  
        }  
  
        public Builder setNeutralOption(String option)  
        {  
            m_values[PromptInfo.NEUTRAL_OPTION.ordinal()] = option;  
  
            return this;  
        }  
  
        public Builder setOptionMessage(String optionMessage)  
        {  
            m_values[PromptInfo.OPTION_MESSAGE.ordinal()] = optionMessage;  
  
            return this;  
        }  
  
        public static Builder builder()  
        {  
            return new Prompt().new Builder();  
        }  
  
        public Prompt build()  
        {  
            return Prompt.this;  
        }  
    }  
  
    public char show()  
    {  
        if (m_values[PromptInfo.TITLE.ordinal()] != null && !m_values[PromptInfo.TITLE.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.TITLE.ordinal()]);  
  
        if (m_values[PromptInfo.MESSAGE.ordinal()] != null && !m_values[PromptInfo.MESSAGE.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.MESSAGE.ordinal()]);  
  
        if (m_values[PromptInfo.POSITIVE_OPTION.ordinal()] != null && !m_values[PromptInfo.POSITIVE_OPTION.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.POSITIVE_OPTION.ordinal()]);  
  
        if (m_values[PromptInfo.NEGATIVE_OPTION.ordinal()] != null && !m_values[PromptInfo.NEGATIVE_OPTION.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.NEGATIVE_OPTION.ordinal()]);  
  
        if (m_values[PromptInfo.NEUTRAL_OPTION.ordinal()] != null && !m_values[PromptInfo.NEUTRAL_OPTION.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.NEUTRAL_OPTION.ordinal()]);  
  
        if (m_values[PromptInfo.OPTION_MESSAGE.ordinal()] != null && !m_values[PromptInfo.OPTION_MESSAGE.ordinal()].isBlank())  
            Console.writeLine(m_values[PromptInfo.OPTION_MESSAGE.ordinal()]);  
  
        return Console.readChar();  
    }  
}
```

###### Anonim Sınıflar

Programcının bildirimde isim vermediği sınıflara **anonim sınıflar (anonymous classes)** denir. Anonim sınıf bildiriminin genel biçimi şu şekildedir:

```java
new <UDT ismi>([argümanlar]) {
	//...
};
```

Buradaki UDT'nin türetmeye (inheritance) veya desteklenme (implementation)  açık bir tür olması gerekir. Örneğin, final olmayan bir sınıf veya bir arayüz olabilir. Bu sentaks ile şu işlem yapılmış olur: **İlgili UDT'den türemiş veya UDT'yi implemente etmiş bir sınıf hem bildirimiş olur hem de o sınıf türünden nesne yaratılmış olur.**  Anonim sınıfları derleyici genel olarak şu şekilde isimlendirme eğilimindedir:

```
<İçinde bulunduğu UDT ismi>$n
```

Burada n soldan sağa ve yukarıdan aşağıya bildirilen anonim sınıfların 1'den başlayan sıra numarasıdır.

Aşağıdaki demo örneği çalıştırıp dinamik türleri gözlemleyiniz.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        A a = new A() {  
            //...  
        };  
  
        B b = new B() {  
            //...  
        };  
  
        IX ix = new IX() {  
            //...  
        };  
  
        Console.writeLine(a.getClass().getName());  
        Console.writeLine(b.getClass().getName());  
        Console.writeLine(ix.getClass().getName());  
    }  
}  
  
class A {  
    //...  
}  
  
abstract class B {  
    //...  
}  
  
interface IX {  
    //...  
}
```

Bir anonim sınıf kendisinden önce bildirilen yerel değişkenleri ve parametre değişkenlerini `effectively final` olarak yakalar (capture).

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readInt("Input a value:");  
  
        A x = new A() {  
            public void foo()  
            {  
                Console.writeLine("value:%d", a);  
  
                for (var arg : args)  
                    Console.writeLine(arg);  
            }  
        };  
  
        x.foo();  
    }  
}  
  
abstract class A {  
    public abstract void foo();  
    //...  
}  
  
class B extends A {  
    //...  
    public void foo()  
    {  
  
    }  
}
```

Bir metot özellikle **soyut** bir türden referansa sahipse o metot genel olarak sanal bir metodu içerisinde çağırıyordur. Bu durumda ilgili metot aslında çağıranın nasıl yaptığını bilmeden yalnızca neyi çağıracağına göre yazılır. Böylesi metotların aldıkları bu tarz parametrelere **callable** ya da **callback** denir. Yani aslında metot mantıksal olarak, içerisinde çağırdığı metodu ya da metotları dışarıdan almış olur. Yapacağı işin detayını dışarıdan alan bu tarz metotlar için **high order method** ya da **vip method** gibi kavramlar kullanılır. 

Aşağıdaki basit örnekte aslında `doWork` metodu **callback** alan bir metottur. Örnekte doWork metodunun türden bağımsız yazılışına ve high order method olmasına odaklanınız.
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readInt("Input a value:");  
  
        A x = new A() {  
            public void foo()  
            {  
                Console.writeLine("value:%d", a);  
  
                for (var arg : args)  
                    Console.writeLine(arg);  
            }  
        };  
  
        Demo.doWork(x);  
  
        AFactory factory = new AFactory();  
  
        Demo.doWork(factory.creaateA(10, 20));  
    }  
}  
  
  
class AFactory {  
    //...  
    public A creaateA(int a, int b)  
    {  
        return new A() {  
            public void foo()  
            {  
                Console.writeLine("%d + %d = %d", a, b, a + b);  
            }  
        };  
    }  
}  
  
  
class Demo {  
    public static void doWork(A a)  
    {  
        //...  
        a.foo();  
    }  
}  
  
abstract class A {  
    public abstract void foo();  
    //...  
}
```

**Timer Sınıfı:** JavaSE'de periyodik işlemler yapmak için tipik olarak `Timer` sınıfı kullanılabilir. Bu sınıf normal akışı etkilemeden yani **asenkron** bir biçimde belirlenen zamanda bir işin yapılmasını sağlar. Bunun için `TimerTask` abstract sınıfının `run` metodu override edilir. TimerTask referansını callback olarak alan çeşitli metotlar ile timer işlemi başlatılır. Timer'ı durdurmak için `Timer` sınıfının `cancel` metodu kullanılır. Timer başlatmak için önce bir Timer nesnesi yaratılır. Biz burada Timer sınıfının default ctor'u ile nesne yaratacağız. Diğer ctor'lar burada ele alınmayacaktır. Timer başlatmak için ise `scheduleXXX` metotları çağrılır. Bu metotların aralarında bazı farklar vardır. İleride bu farklar alınacaktır. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Timer;  
import java.util.TimerTask;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var timer = new Timer();  
        var ch = Console.readChar("Input a char:");  
  
        timer.scheduleAtFixedRate(new CharacterDisplayTask(ch), 1000, 1000);  
        Console.writeLine("main ends!");  
    }  
}
  
class CharacterDisplayTask extends TimerTask {  
    private final char m_character;  
  
    public CharacterDisplayTask(char character)  
    {  
        m_character = character;  
    }  
  
    public void run()  
    {  
        Console.write(m_character);  
    }  
}
```


Yukarıdaki demo aşağıdaki gibi anonim sınıf kullanarak da yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Timer;  
import java.util.TimerTask;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var timer = new Timer();  
        var ch = Console.readChar("Input a char:");  
  
        timer.scheduleAtFixedRate(new TimerTask() {  
            public void run()  
            {  
                Console.write(ch);  
            }  
        }, 1000, 1000);  
        Console.writeLine("main ends!");  
    }  
}
```

Yukarıdaki demo aşağıdaki gibi de yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.Timer;  
import java.util.TimerTask;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var timer = new Timer(); 
        var ch = Console.readChar("Input a char:");  
  
        timer.scheduleAtFixedRate(CharacterDisplayUtil.creteTimerTask(ch), 1000, 1000);  
        Console.writeLine("main ends!");  
    }  
}  
  
class CharacterDisplayUtil {  
    public static TimerTask creteTimerTask(char ch)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                Console.write(ch);  
            }  
        };  
    }  
}
```

Aşağıdaki demo örnekte basit bir dijital saat yapılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDateTime;  
import java.time.LocalTime;  
import java.time.format.DateTimeFormatter;  
import java.util.Timer;  
import java.util.TimerTask;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var timer = new Timer();  
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH.mm.ss");  
  
        timer.scheduleAtFixedRate(LocalDateTimeDisplayUtil.createTask(formatter), 0, 1000);  
    }  
}  
  
class LocalDateTimeDisplayUtil {  
    public static TimerTask createTask(DateTimeFormatter formatter)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                Console.write("%s\r", formatter.format(LocalDateTime.now()));  
            }  
        };  
    }  
}
```

Timer sınıfının iki parametreli schedule metotları timeout işleminde kullanılır. Bir timer'ı durdurmak (terminate) için cancel metodu çağrılabilir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.time.LocalDateTime;  
import java.time.format.DateTimeFormatter;  
import java.util.Timer;  
import java.util.TimerTask;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var timer = new Timer();    
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH.mm.ss");  
        var task = new TimerTask() {  
            public void run()  
            {  
                Console.writeLine("Timeout:%s", formatter.format(LocalDateTime.now()));  
                timer.cancel();  
            }  
        };  
  
        Console.writeLine("Now:%s", formatter.format(LocalDateTime.now()));  
        timer.schedule(task, 5000);  
    }  
}
```

**TimeUnit enum sınıfı:** Zaman birimini temsil eden bir önemli bir enum sınıfıdır. Sınıfın pek çok yararlı metodu vardır. `convert` metodu istenilen birime dönüştürmek için kullanılabilir. Ayrıca ilgili birimlere dönüşüm yapılması için kullanılan `toXXX` metotları da bulunur.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.concurrent.TimeUnit;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var days = Console.readLong("Input days left:");  
  
            if (days <= 0)  
                break;  
  
            var hour = TimeUnit.HOURS.convert(days, TimeUnit.DAYS);  
  
            Console.writeLine("%d days is %d hours",  days, hour);  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
import java.util.concurrent.TimeUnit;  
  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var days = Console.readLong("Input days left:");  
  
            if (days <= 0)  
                break;  
  
            var hour = TimeUnit.DAYS.toHours(days);  
  
            Console.writeLine("%d days is %d hours",  days, hour);  
        }  
    }  
}

```
**Sınıf Çalışması:** Aşağıdaki `Alarm` isimli sınıfı `SchedulerLib` içerisinde sınıfın public bölümünü değiştirmeden yazınız:

```java
public class Alarm {  
    public Alarm(LocalTime time)  
    {  
        throw new UnsupportedOperationException("Not implemented yet.");  
    }  
  
    public Alarm(LocalDateTime dateTime)  
    {  
        throw new UnsupportedOperationException("Not implemented yet.");  
    }  
  
    public Alarm(LocalDate date)  
    {  
        throw new UnsupportedOperationException("Not implemented yet.");  
    }  
  
    public void start(TimerTask timerTask)  
    {  
        throw new UnsupportedOperationException("Not implemented yet.");  
    }  
  
    public void cancel()  
    {  
        throw new UnsupportedOperationException("Not implemented yet.");  
    }  
}
```

**Açıklamalar:**

- Sınıfın `LocalTime` parametreli ctor'u ile yaratılan nesne için, aldığı zaman geldiğinde `start` metodu ile verilen **callback**'e ilişkin metot çağrılacaktır.

- Sınıfın `LocalDateTime` parametreli ctor'u ile yaratılan nesne için, aldığı tarih-zaman geldiğinde `start` metodu ile verilen **callback**'e ilişkin metot çağrılacaktır

- Sınıfın `LocalDate` parametreli ctor'u ile yaratılan nesne için, aldığı tarih geldiğinde (geceyarısı) geldiğinde `start` metodu ile verilen **callback**'e ilişkin metot çağrılacaktır.

- Sınıf tarihin, zamanın ya da tarih zamanın geçmiş olup olmadığını kontrol etmeyecektir.

- Sınıfı `Timer` kullanarak yazınız

- Bir `Alarm` nesnesinden **yalnızca bir kez** start yapılabilecektir.

- Sınıfın cancel metodu Alarm'ı iptal eder.

**Çözüm:**

**Test kodu:**

```java
package org.csystem;  
  
import org.csystem.scheduler.timeout.Alarm;  
import org.csystem.util.thread.ThreadUtil;  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.time.LocalTime;  
import java.util.TimerTask;  
  
public class AlarmLocalTimeConstructorTest {  
    private static final long MILLISECOND = 7000;  
    private static final int SECOND = 5;  
  
    private TimerTask createTimerTask(LocalTime time)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                var now = LocalTime.now().withNano(0);  
  
                Assertions.assertEquals(now, time.withNano(0));  
            }  
        };  
    }  
    @Test  
    void test()  
    {  
        var time = LocalTime.now().plusSeconds(SECOND);  
        Alarm alarm = new Alarm(time);  
  
        alarm.start(createTimerTask(time));  
        ThreadUtil.sleep(MILLISECOND);  
    }  
}
```

**Alarm sınıfı:**
```java
package org.csystem.scheduler.timeout;  
  
import java.time.LocalDate;  
import java.time.LocalDateTime;  
import java.time.LocalTime;  
import java.util.Timer;  
import java.util.TimerTask;  
  
public class Alarm {  
    private final LocalDateTime m_dateTime;  
    private final Timer m_timer;  
  
    private TimerTask createTimerTask(TimerTask task)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                var now = LocalDateTime.now();  
  
                if (now.isBefore(m_dateTime))  
                    return;  
  
                task.run();  
                m_timer.cancel();  
            }  
        };  
    }  
  
    public Alarm(LocalTime time)  
    {    
        this(time.atDate(LocalDate.now()));  
    }    
    
    public Alarm(LocalDateTime dateTime)  
    {    
        m_dateTime = dateTime;  
        m_timer = new Timer();  
    }    
    
    public Alarm(LocalDate date)  
    {    
        this(date.atTime(0, 0));  
    }    
    
    public void start(TimerTask task)  
    {    
        m_timer.scheduleAtFixedRate(createTimerTask(task), 0, 1000);  
    }    
    
    public void cancel()    
    {    
        m_timer.cancel();  
    }    
}
```

Yukarıdaki Alarm sınıfının start metodu aslında kötü tasarlanmıştır. Aldığı callback'e ilişkin türün abstract sınıf olması yerine bir interface olması NYPT açısından daha anlamlı ve profesyonel olacaktır. Bu durumda start metodununun TimerTask türünden parametresi yerine JavaSE'de Runnable arayüzü türünden parametreye sahip olması daha iyi bir teknik olarak düşünülebilir. Alarm sınıfının aşağıdaki versiyonunu inceleyiniz.

```java
package org.csystem.scheduler.timeout;  
  
import java.time.LocalDate;  
import java.time.LocalDateTime;  
import java.time.LocalTime;  
import java.util.Timer;  
import java.util.TimerTask;  
  
public class Alarm {  
    private final LocalDateTime m_dateTime;  
    private final Timer m_timer;  
  
    private TimerTask createTimerTask(Runnable task)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                var now = LocalDateTime.now();  
  
                if (now.isBefore(m_dateTime))  
                    return;  
  
                task.run();  
                m_timer.cancel();  
            }  
        };  
    }  
  
    public Alarm(LocalTime time)  
    {    
        this(time.atDate(LocalDate.now()));  
    }    
    
    public Alarm(LocalDateTime dateTime)  
    {    
        m_dateTime = dateTime;  
        m_timer = new Timer();  
    }    
    
    public Alarm(LocalDate date)  
    {    
        this(date.atTime(0, 0));  
    }    
    
    public void start(Runnable task)  
    {    
        m_timer.scheduleAtFixedRate(createTimerTask(task), 0, 1000);  
    }    
    
    public void cancel()    
    {    
        m_timer.cancel();  
    }    
}
```

**Sınıf Çalışması:** Aşağıdaki geri sayım işlemini yapan `CountDownScheduler` isimli sınıfı public bölümünü değiştirmeden `SchedulerLib` içerisinde yazınız.

```java
package org.csystem.scheduler.timeout;  
  
import java.util.concurrent.TimeUnit;  
  
public abstract class CountDownScheduler {  
    protected CountDownScheduler(long durationInFuture, long countDownInterval, TimeUnit timeUnit)  
    {  
        throw new UnsupportedOperationException("Not yet implemented.");  
    }  
  
    protected CountDownScheduler(long millisInFuture, long countDownInterval)  
    {  
        throw new UnsupportedOperationException("Not yet implemented.");  
    }  
  
    public abstract void onTick(long remainingMilliseconds);  
    public abstract void onFinish();  
  
    public final void start()  
    {  
        throw new UnsupportedOperationException("Not yet implemented.");  
    }  
  
    public final void cancel()  
    {  
        throw new UnsupportedOperationException("Not yet implemented.");  
    }  
}
```


**Açıklamalar:**

- Sınıfın ctor'ları ilgili parametrelere göre geri sayımın her adımında `onTick` metodunu çağıracaktır. Geri sayım tamamlandığında ise onFinish metodu çağrılacaktır. `onTick` metoduna kalan milisaniye sayısı argüman olarak geçilecektir.
Örnek bir kullanım şu şekildedir:
```java
new CountDownScheduler(10000, 1000) {
       public void onTick(long ms)
       {
           //Her saniyede bir çağrılacak ve kalan zaman (milisaniye cinsinden) argüman olarak geçilmiş olacak
       }

       public void onFinish()
       {
           //10 saniye sonunda yani geri sayım tamamlandığında çağrılacak
       }
   }.start();
```

Başka bir örnek bir kullanım şu şekildedir:

```java
new CountDownScheduler(10, 1, TimeUnit.SECONDS) {
       public void onTick(long ms)
       {
           //Her saniyede bir çağrılacak ve kalan zaman (milisaniye cinsinden) argüman olarak geçilmiş olacak
       }

       public void onFinish()
       {
           //10 saniye sonunda yani geri sayım tamamlandığında çağrılacak
       }
   }.start();
```

- Sınıfı `Timer` sınıfını kullanarak yazınız

- Sınıfı bir `CountDownScheduler` nesnesi ile **yalnızca bir kez** geri sayım yapacak şekilde yazınız.

```java
package org.csystem.scheduler.timeout;  
  
import java.util.Timer;  
import java.util.TimerTask;  
import java.util.concurrent.TimeUnit;  
  
public abstract class CountDownScheduler {  
    private final Timer m_timer;  
    private final long m_millisInFuture;  
    private final long m_countDownInterval;  
  
    private TimerTask createTimerTask()  
    {  
        return new TimerTask() {  
            long duration;  
            public void run()  
            {  
                if (duration >= m_millisInFuture) {  
                    m_timer.cancel();  
                    onFinish();  
                    return;  
                }  
  
                duration += m_countDownInterval;  
                onTick(duration);  
            }  
        };  
    }  
  
    protected CountDownScheduler(long durationInFuture, long countDownInterval, TimeUnit timeUnit)  
    {  
        this(timeUnit.toMillis(durationInFuture), timeUnit.toMillis(countDownInterval));  
    }  
  
    protected CountDownScheduler(long millisInFuture, long countDownInterval)  
    {  
        m_timer = new Timer();  
        m_millisInFuture = millisInFuture;  
        m_countDownInterval = countDownInterval;  
    }  
  
    public abstract void onTick(long remainingMilliseconds);  
    public abstract void onFinish();  
  
    public final void start()  
    {  
        m_timer.scheduleAtFixedRate(createTimerTask(), 0, m_countDownInterval);  
    }  
  
    public final void cancel()  
    {  
        m_timer.cancel();  
    }  
}
```

**Sınıf Çalışması:** Aşağıdaki sınıfı açıklamalara göre yazınız.

```java
package org.csystem.scheduler.timeout;  
  
import java.util.concurrent.TimeUnit;  
  
public abstract class CountDownSchedulerX extends CountDownScheduler {  
    protected CountDownSchedulerEx(long durationInFuture, long countDownInterval, TimeUnit timeUnit)  
    {  
        this(timeUnit.toMillis(durationInFuture), timeUnit.toMillis(countDownInterval));  
    }  
  
    protected CountDownSchedulerEx(long millisInFuture, long countDownInterval)  
    {  
        super(millisInFuture, countDownInterval);  
    }  
  
    public abstract void onStart();  
    
    public void startX()
    {
	    throw new UnsupportedOperationException("Not yet implemented");
    }
}
```

**Açıklamalar:** 
- Sınıf SchedulerLib içerisinde yazılacaktır
- Sınıfın kullanımına ilişkin örnekleri inceleyiniz

```java
return new CountDownSchedulerX(TOTAL_SECONDS, PERIOD_IN_SECONDS, TimeUnit.SECONDS) {  
    public void onStart()  
    {  
        //Geri sayım başlatıldığında bir kez çağrılacak
    }  
  
    public void onTick(long remainingMilliseconds)  
    {  
        //Her saniyede bir çağrılacak ve kalan zaman (milisaniye cinsinden) argüman olarak geçilmiş olacak
    }  
  
    public void onFinish()  
    {  
        //10 saniye sonunda yani geri sayım tamamlandığında çağrılacak
    }  
}.startX();
```
- Sınıfın public bölümünü değiştirmeden istediğiniz eklemeyi yapabilirsiniz.

```java
package org.csystem.scheduler.timeout;  
  
import java.util.concurrent.TimeUnit;  
  
public abstract class CountDownSchedulerX extends CountDownScheduler {  
    protected CountDownSchedulerX(long durationInFuture, long countDownInterval, TimeUnit timeUnit)  
    {  
        this(timeUnit.toMillis(durationInFuture), timeUnit.toMillis(countDownInterval));  
    }  
  
    protected CountDownSchedulerX(long millisInFuture, long countDownInterval)  
    {  
        super(millisInFuture, countDownInterval);  
    }  
  
    public abstract void onStart();  
  
    public void startX()  
    {  
        onStart();  
        start();  
    }  
}
```

##### Lambda İfadeleri

Lambda ifadeleri (lambda expressions) (LE) Java 8 ile dile eklenmiştir. Bazı kaynaklarda LE için **lambda fonksiyonlar (lambda functions)** denir.  Günümüzde modern ve yüksek seviyeli programlama dillerinin hemen hepsinde bulunmaktadır. LE kullanılarak çok karmaşık ifadeler yazılabilse de pratikte aşağıdaki 8 genel biçime indirgenebilir:

```java
1. (<parametre isim listesi>) -> <ifade>
2. (<parametre isim listesi>) -> {...}
3. <parametre ismi> -> <ifade>
4. <parametre ismi> -> {...}
5. () -> <ifade>
6. () -> {...}
7. (<tür değişken listesi>) -> <ifade>
8. (<tür değişken listesi>) -> {...}
```
LE'ler uygun **functional interface** referanslarına atanabilirler. Anımsanacağı gibi **bir ve yalnız bir tane abstract metodu olan** arayüzler **functional interface** olarak kullanılabilirler. Lambda ifadeleri anonim sınıfların daha gelişmiş biçimi olarak düşünülebilir ancak anonim sınıfların yerine her durumda geçmez. Örneğin bir anonim sınıf türünden referans ilgili sınıf ya da arayüz referansına atanabilirken lambda ifadeleri fonksiyonel arayüz referanslarına atanabilir. 

**Bir lambda ifadesi atandığı fonksiyonel arayüz referansının abstract metodu yerine geçer.** Şüphesiz derleyicinin ürettiği kodda fonksiyonel arayüzün ilgili metodu lambda ifadesinde belirtilen kodlarla override edilmiş olur. 

JavaSE'de bir çok fonksiyonel arayüz vardır. Özellikle `Java 8` ile birlikte `java.util.function` paketi içerisinde bir grup fonksiyonel arayüz pek çok yerde kullanılmaktadır. Bu arayüzler ileride ele alınacaktır. LE yazıldığında derleyicinin ürettiği koda **closure** denir. Aslında closure terimi LE ile yayılmış olsa da aslında anonim, nested, inner ve local sınıflar için üretilen kodlar da closure olarak düşünülebilir. LE ile üretilen kodlar için genel olarak ayrı byte code üretilmez. LE ile üretilen kodların detayları Java ile Uygulama  Geliştirme 2 kursunda ele alınacaktır. Bir LE de kendisinden önce bildirilen yerel ve parametre değişkenlerini `effectively final` olarak yakalar (capture).

LE'de `->` atomundan önce yerine geçtiği abstract metodun parametreleri bulunur. Örneğin metodun birden fazla parametresi varsa  `1`, `2` veya `7`, `8` biçimlerinden biri kullanılabilir. Ya da örneğin yerine geçtiği abstract metodun parametresi yoksa `5` ve `6` biçimleri, tek parametreli ise `3` ve `4.` *biçimler kullanılabilir.* `1`, `2`, `3` ve `4.` biçimlerde parametre değişkenleri atanan fonksiyonel arayüz referansına ilişkin abstract metot ile aynı sayıda verilmelidir ve parametreler için `tür tespiti (type inference/deduction)` buradan hareketle yapılır.

Yukarıdaki `1`, `3`, `5`, `7` ile belirtilen genel biçimlerde bir ifade yazılır. Eğer LE'nin yerine geçtiği abstract metodun geri dönüş değeri varsa yazılan ifadenin değeri geri dönüş değeri olarak verilmiş olur. Bu biçimlerde return deyimi yazılması error oluşturur. `2`, `4`, `6` ve `8` biçimlerinde tek bir metodun gövdesi yazılabilir. Eğer hedef metodun geri dönüş değeri varsa bu biçimlerde return deyimi akışın her noktasında olmak zorundadır. LE içerisinde kullanılan parametre değişkenlerinin faaliyet alanı (scope) LE boyuncadır.

`7` ve `8.` biçimlerde değişkenler için tür bilgisi yazılır. Bir değişken için tür bilgisi yazıldığında hepsi için yazılmalıdır. `Java 11` ile birlikte LE'nin parametre değişkenlerinin tür bilgisi için var yazılabilmektedir. Şüphesiz var yazıldığında da türün derleyici tarafından tespit edilebilmesi gerekir.

**Genel olarak söylemek gerekirse LE ile atandığı fonksiyonel arayüz referansına ilişkin abstract metodun karşılıklı olarak uyumlu olması gerekir. Aksi durumda error oluşur.**

Aşağıdaki demo örneği inceleyiniz. Örnekte callable'ın 3 farklı şekilde verildiğine dikkat ediniz.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var value = Console.readInt("Input a number:");  
        var addOp1 = new AddOperator(value);  
  
        Console.writeLine(Util.doOperation(10, 20, addOp1));  
  
        var addOp2 = new IIntBinaryOperator() {  
            public int applyAsInt(int a, int b)  
            {  
                return a * b * value;  
            }  
        };  
  
        Console.writeLine(Util.doOperation(10, 20, addOp2));  
  
        Console.writeLine(Util.doOperation(10, 20, (a, b) -> a + b + value));  
    }  
}  
  
class AddOperator implements IIntBinaryOperator {  
    private final int m_value;  
  
    public AddOperator(int value)  
    {  
        m_value = value;  
    }  
  
    public int applyAsInt(int a, int b)  
    {  
        return a + b + m_value;  
    }  
}  
  
class Util {  
    public static int doOperation(int a, int b, IIntBinaryOperator binaryOperator)  
    {  
        Console.writeLine("%d, %d", a, b);  
  
        return binaryOperator.applyAsInt(a, b);  
    }  
}  
  
interface IIntBinaryOperator {  
    int applyAsInt(int a, int b);  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var value = Console.readInt("Input a number:");  
  
        Console.writeLine(Util.doOperation(10, 20, (a, b) -> {Console.writeLine("value:%d", value); return a + b + value;}));  
    }  
}  
  
class Util {  
    public static int doOperation(int a, int b, IIntBinaryOperator binaryOperator)  
    {  
        Console.writeLine("%d, %d", a, b);  
  
        return binaryOperator.applyAsInt(a, b);  
    }  
}  
  
interface IIntBinaryOperator {  
    int applyAsInt(int a, int b);  
}
```

SchedulerLib içerisindeki `AlarmLocalTimeConstructorTest` sınıfının `test` metodunu inceleyiniz:

```java
package org.csystem.scheduler.timeout;  
  
import java.time.LocalDate;  
import java.time.LocalDateTime;  
import java.time.LocalTime;  
import java.util.Timer;  
import java.util.TimerTask;  
  
public class Alarm {  
    private final LocalDateTime m_dateTime;  
    private final Timer m_timer;  
  
    private TimerTask createTimerTask(Runnable task)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                var now = LocalDateTime.now();  
  
                if (now.isBefore(m_dateTime))  
                    return;  
  
                task.run();  
                m_timer.cancel();  
            }  
        };  
    }  
  
    public Alarm(LocalTime time)  
    {    
        this(time.atDate(LocalDate.now()));  
    }    
    
    public Alarm(LocalDateTime dateTime)  
    {    
        m_dateTime = dateTime;  
        m_timer = new Timer();  
    }    
    
    public Alarm(LocalDate date)  
    {    
        this(date.atTime(0, 0));  
    }    
    
    public void start(Runnable task)  
    {    
        m_timer.scheduleAtFixedRate(createTimerTask(task), 0, 1000);  
    }    
    
    public void cancel()    
    {    
        m_timer.cancel();  
    }    
}
```

Test kodu:
```java
package org.csystem.scheduler.timeout;  
  
import org.csystem.util.thread.ThreadUtil;  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.time.LocalTime;  
  
public class AlarmLocalTimeConstructorTest {  
    private static final int SECOND = 5;  
  
    @Test  
    void test()  
    {  
        var time = LocalTime.now().plusSeconds(SECOND);  
        Alarm alarm = new Alarm(time);  
  
        alarm.start(() -> Assertions.assertEquals(LocalTime.now().withNano(0), time.withNano(0)));  
        ThreadUtil.sleep(SECOND * 1000 + 1000);  
    }  
}
```

Aşağıdaki demo örnekteki metot çağrılarındaki lambda ifadelerinde tür belirtilmemesi durumunda `ambiguity` oluşur.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var value = Console.readInt("Input a number:");  
  
        Console.writeLine(Util.doOperation(10, 20, (int a, int b) -> a + b + value));  
        Console.writeLine(Util.doOperation(10, 20, (double a, double b) -> a + b + value));  
    }  
}  
  
class Util {  
    public static int doOperation(int a, int b, IIntBinaryOperator binaryOperator)  
    {  
        Console.writeLine("int -> %d, %d", a, b);  
  
        return binaryOperator.applyAsInt(a, b);  
    }  
  
    public static double doOperation(double a, double b, IDoubleBinaryOperator binaryOperator)  
    {  
        Console.writeLine("double -> %f, %f", a, b);  
  
        return binaryOperator.applyAsDouble(a, b);  
    }  
}  
  
interface IIntBinaryOperator {  
    int applyAsInt(int a, int b);  
}  
  
interface IDoubleBinaryOperator {  
    double applyAsDouble(double a, double b);  
}
```


**Sınıf Çalışması:** Aşağıdaki `Scheduler` isimli sınıfı SchedulerLib içerisinde açıklamalara göre yazınız

```java
package org.csystem.scheduler;  
  
import java.util.concurrent.TimeUnit;  
  
public class Scheduler {  
    public Scheduler(long interval, TimeUnit timeUnit)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public Scheduler(long intervalInMillis)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public Scheduler(long interval, long delay, TimeUnit timeUnit)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public Scheduler(long intervalInMillis, long delay)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public final Scheduler schedule(Runnable task)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public final void cancel()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
}
```

**Açıklamalar:**
- Sınıf Timer sınıfının Java 8+ uyumlu olarak da kullanılabilen daha gelişmiş biçimidir.
- Sınıfı Timer sınıfı kullanarak ancak türetme yapmadan yazınız.
- Sınıfın public bölümü değiştirilmeden istediğiniz eklemeyi yapabilirsiniz.
- Bir Scheduler nesnesi ile yalnızca bir kez schedule işlemi yapılabilecektir.

```java
package org.csystem.scheduler;  
  
import java.util.Timer;  
import java.util.TimerTask;  
import java.util.concurrent.TimeUnit;  
  
public class Scheduler {  
    private final Timer m_timer;  
    private final long m_delay;  
    private final long m_interval;  
  
    private static TimerTask createTimerTask(Runnable task)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                task.run();  
            }  
        };  
    }  
  
    public Scheduler(long interval, TimeUnit timeUnit)  
    {  
        this(timeUnit.toMillis(interval));  
    }  
  
    public Scheduler(long intervalInMillis)  
    {  
        this(intervalInMillis, 0);  
    }  
  
    public Scheduler(long interval, long delay, TimeUnit timeUnit)  
    {  
        this(timeUnit.toMillis(interval), timeUnit.toMillis(delay));  
    }  
  
    public Scheduler(long intervalInMillis, long delay)  
    {  
        m_timer = new Timer();  
        m_interval = intervalInMillis;  
        m_delay = delay;  
    }  
  
    public final Scheduler schedule(Runnable task)  
    {  
        m_timer.scheduleAtFixedRate(createTimerTask(task), m_delay, m_interval);  
  
        return this;  
    }  
  
    public final void cancel()  
    {  
        m_timer.cancel();  
    }  
}
```

Test Kodu:

```java
package org.csystem.scheduler;  
  
import org.csystem.util.thread.ThreadUtil;  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.util.concurrent.TimeUnit;  
  
public class SchedulerTest {  
    private int m_count;  
  
    @Test  
    void test()  
    {  
        var scheduler = new Scheduler(1, TimeUnit.SECONDS).schedule(() -> ++m_count);  
  
        ThreadUtil.sleep(5_000);  
        scheduler.cancel();  
  
        Assertions.assertEquals(6, m_count);  
    }  
}
```

Scheduler sınıfının aşağıdaki versiyonunu inceleyiniz

```java
package org.csystem.scheduler;  
  
import java.util.Timer;  
import java.util.TimerTask;  
import java.util.concurrent.TimeUnit;  
  
public class Scheduler {  
    private final Timer m_timer;  
    private final long m_delay;  
    private final long m_interval;  
  
    private static TimerTask createTimerTask(Runnable task)  
    {  
        return new TimerTask() {  
            public void run()  
            {  
                task.run();  
            }  
        };  
    }  
  
    private Scheduler(long intervalInMillis, long delay)  
    {  
        m_timer = new Timer();  
        m_interval = intervalInMillis;  
        m_delay = delay;  
    }  
  
    public static Scheduler of(long interval, TimeUnit timeUnit)  
    {  
        return of(timeUnit.toMillis(interval));  
    }  
  
    public static Scheduler of(long intervalInMillis)  
    {  
        return of(intervalInMillis, 0);  
    }  
  
    public static Scheduler of(long interval, long delay, TimeUnit timeUnit)  
    {  
        return of(timeUnit.toMillis(interval), timeUnit.toMillis(delay));  
    }  
  
    private static Scheduler of(long intervalInMillis, long delay)  
    {  
        return new Scheduler(intervalInMillis, delay);  
    }  
  
    public final Scheduler schedule(Runnable task)  
    {  
        m_timer.scheduleAtFixedRate(createTimerTask(task), m_delay, m_interval);  
  
        return this;  
    }  
  
    public final void cancel()  
    {  
        m_timer.cancel();  
    }  
}
```

```java
package org.csystem.scheduler;  
  
import org.csystem.util.thread.ThreadUtil;  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.util.concurrent.TimeUnit;  
  
public class SchedulerTest {  
    private int m_count;  
  
    @Test  
    void test()  
    {  
        var scheduler = Scheduler.of(1, TimeUnit.SECONDS).schedule(() -> ++m_count);  
  
        ThreadUtil.sleep(5_000);  
        scheduler.cancel();  
  
        Assertions.assertEquals(6, m_count);  
    }  
}
```

###### Method Reference

Bir metodu referans etmek için kullanılan ifadeye **metot referansı (method reference) (MR)** denir. MR, Java 8 ile birlikte dile eklenmiştir ve belirli koşullar altında kullanılabilmektedir.  Bir MR, abstract metodu, geri dönüş değeri ve parametrik yapısı ile aynı olan bir fonksiyonel arayüz referansına atanabilir. MR'nin genel biçimi şu şekildedir:

```java
<isim1>::<isim2>
```

- isim1 şunlardan biri olabilir: UDT ismi, referans ismi.
- isim2 şunlardan biri olabilir: metot ismi, new anahtar sözcüğü olabilir.


MR 4(dört) çeşittir:
1. static method reference.
2. reference to an instance method of a particular object.
3. reference to an instance method of any object of a particular type.
4. constructor reference.

Aşağıdaki demo örnekte kullanılan MR'leri inceleyiniz

```java
package org.csystem.app;

import com.karandev.io.util.console.Console;
import org.csystem.util.numeric.NumberUtil;

import java.util.Random;

class Application {
    public static void run(String[] args)
    {
        var random = new Random();

        IIntBinaryOperator ibo = IntOperation::multiply; //1 -> Lambda karşılığı: (a, b) -> IntOperation.multiply(a, b);

        Console.writeLine(ibo.applyAsInt(10, 20));
        Console.writeLine("------------------------------------------------------------------");

        ibo = Integer::sum; //1
        Console.writeLine(ibo.applyAsInt(10, 20));
        Console.writeLine("------------------------------------------------------------------");

        IIntPredicate intPredicate = NumberUtil::isPrime; //1 -> Lambda karşılığı: a -> NumberUtil.isPrime(a);
        Console.writeLine(intPredicate.test(1_000_003) ? "Asal" : "Asal değil");
        Console.writeLine("------------------------------------------------------------------");

        IIntSupplier intSupplier = random::nextInt; //2 -> Lambda karşılığı:() -> random.nextInt();
        Console.writeLine(intSupplier.get());
        Console.writeLine("------------------------------------------------------------------");

        IIntRandomBoundSupplier intRandomBoundSupplier = Random::nextInt; //3 -> Lambda karşılığı: (r, b) -> r.nextInt(b);
        Console.writeLine(intRandomBoundSupplier.get(random, 100));
        Console.writeLine("------------------------------------------------------------------");

        IStringToIntConverter converter = String::length; //3 -> Lambda karşılığı: s -> s.length();
        Console.writeLine(converter.convert("ankara"));
        Console.writeLine("------------------------------------------------------------------");

        IIntValueFactory intValueFactory = IntValue::new; //4 -> Lambda karşılığı: a -> new IntValue(a);
        Console.writeLine(intValueFactory.create(10).getValue());
        Console.writeLine("------------------------------------------------------------------");

        IIntValueDefaultFactory intValueDefaultFactory = IntValue::new; //4 -> Lambda karşılığı: () -> new IntValue();
        Console.writeLine(intValueDefaultFactory.create().getValue());
        Console.writeLine("------------------------------------------------------------------");
    }
}

class IntOperation {
    public static int multiply(int a, int b)
    {
        return a * b;
    }
}

class IntValue {
    private int m_value;

    public IntValue()
    {
    }

    public IntValue(int value)
    {
        m_value = value;
    }

    public int getValue()
    {
        return m_value;
    }

    //...
}

interface IIntValueFactory {
    IntValue create(int val);
}

interface IIntValueDefaultFactory {
    IntValue create();
}

interface IIntBinaryOperator {
    int applyAsInt(int a, int b);
}

interface IIntPredicate {
    boolean test(int a);
}

interface IIntSupplier {
    int get();
}

interface IIntRandomBoundSupplier {
    int get(Random random, int bound);
}

interface IStringToIntConverter {
    int convert(String str);
}
```

Programlama pratiği açısından kullanılma durumuna göre tercih şu sırayla olmalıdır:
1. MR
2. LE
3. Anonymous class

 Pek çok static kod analizi aracı da bu sıraya göre kullanım önerisi sunar. Ancak programcı `static kod analizi aracı nasılsa uyarır` fikriyle kullanmamalıdır.

Java 8 ile birlikte `java.util.function` paketi içerisinde bir grup fonksiyonel arayüz eklenmiştir. Bu arayüzler JavaSE'de pek çok yerde kullanılmaktadır. Bu arayüzler anlaşılması ve akılda tutulması açısından şu şekilde gruplandırılabilir:

**Function arayüzleri:** Bu arayüzler bir ya da birden fazla girdi (input) alır ve bir değer üretilmesini sağlar. Bunların en genel olanları `Function` ve `BiFunction` arayüzleridir. Bu arayüzlerin abstract metotları `applyXXX` biçiminde isimlendirilmiştir.

**Operatör arayüzler:** Bu arayüzler bir ya da iki girdi alır ve bir değer üretilmesini sağlar. Bu arayüzler Function arayüzlerinin adeta özelleştirilmiş biçimidir. Generic olanlar genel olarak `Function` ya da `BiFunction` arayüzlerinden türetilmiştir. Bu arayüzlerin abstract metotları `applyXXX` biçiminde isimlendirilmiştir.

**Predicate arayüzleri:** Bu arayüzler bir ya da ik tane girdi alır ve sonucunda boolean bir değer üretilmesini sağlar. Bu arayüzlerin abstract metotları `test` biçiminde isimlendirilmiştir.

**Consumer arayüzleri:** Bu arayüzler bir ya da iki tane girdi alır ve sonucunda bir değer üretmez. Bu arayüzlerin abstract metotları `acceptXXX` biçiminde isimlendirilmiştir. Bu abstract metotların geri dönüş değeri yoktur.

**Supplier arayüzleri:** Bu arayüzler bir girdi almadan değer üretilmesini sağlar. Bu arayüzlerin abstract metotları `getXXX` biçiminde isimlendirilmiştir.

**Anahtar Notlar:** Yukarıdaki gruplara bakıldığında hiç girdi almayıp, bir değer de üretmeyen (yani parametresiz ve geri dönüş değeri olmayan bir abstract metodu olan) bir fonksiyonel arayüz **yoktur**. Bu ihtiyaç zaten Java'da ilk zamanlardan beri bulunan `Runnable` arayüzü ile giderilmiştir. Yani aslında `Runnable` arayüzü ayrı bir grup olarak düşünülebilir.

Aşağıdaki örnekte klavyeden alınan sayı kadar long türden asal sayı rassal olarak üretilmiştir ve stdout'a basılmıştır. **Burada callback'lerin nasıl verildiğine odaklanınız. İlgili türler ve metotlar ileride detaylı olarak ele alınacaktır**

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
import java.util.stream.LongStream;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var count = Console.readInt("Input count:");  
        var random = new Random();  
  
        LongStream.generate(random::nextLong).filter(NumberUtil::isPrime).limit(count).forEach(Console::writeLine);  
    }  
}
```

Aşağıdaki örnekte klavyeden alınan sayı kadar long türden asal sayı, yine klavyeden alınan sınırlar içerisinde rassal olarak üretilmiştir ve stdout'a basılmıştır. **Burada callback'lerin nasıl verildiğine odaklanınız. İlgili türler ve metotlar ileride detaylı olarak ele alınacaktır**

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
import java.util.stream.LongStream;  
  
class Application {  
    public static void run(String[] args)  
    {  
        var count = Console.readInt("Input count:");  
        var origin = Console.readLong("Input origin:");  
        var bound = Console.readLong("Input bound:");  
        var random = new Random();  
          
        LongStream.generate(() -> random.nextLong(origin, bound)).filter(NumberUtil::isPrime).limit(count).forEach(Console::writeLine);  
    }  
}
```

##### Annotation

Anotation'lar modern programlama dillerine gittikçe daha fazla girmeye başlamıştır. Gerçekten `C++`, `C#`, `Kotlin`, `Swift`, `Python` gibi dillerde de çeşitli isimlerle bulunur. Bu kavram çeşitli dillerde çeşitli isimlerle anılmaktadır. Örneğin `C++` ve `C#` dillerinde attribute denilmektedir. Java'ya annotation'lar `Java 1.5` ile eklenmiştir. Java'da annotation'lar, genel olarak bir sentaktik elemanının önüne getirilebilen (işaretlenebilen) ve `@` işareti ile başlatılan user defined type'lardır. Annotation'lar ile işaretlenebilen (mark) sentaktik elemanlarından bazıları şunlardır:

- Sınıf bildirimleri
- Arayüz bildirimleri
- Enum class bildirimleri
- Annotation bildirimleri
- Record bildirimleri
- Metot bildirimleri
- Veri elemanı bildirimleri
- Metot parametre değişkeni bildirimleri
- `...`

**Anahtar Notlar:** Annotation'lar genel olarak derleyicinin, kod üreten bazı araçların (plugin) veya çalışma zamanında bir kod tarafından bakılıp ona göre işlem yapıldığı durumlarda kullanılır. Örneğin bir metot `org.junit` paketindeki `@Test` annotation'ı ile işaretlendiğinde JUnit o metodu test metodu olarak çalıştıracağını anlar. JUnit `@Test` ile işaretlenmemiş bir metodu test metodu olarak düşünmez.

**Anahtar Notlar:** Bildirilen bir annotation'ların programlamada kullanımı `reflection` isimli konuda ele alınacaktır.

Bir annotation **@interface** ile bildirilebilir. Genel biçimi şu şekildedir:

```java
[public] @interface <isim> {
	//...
}
```
Annotation'ın elemanları (member) olabilir. Bu elemanlara genel olarak **attribute** ya da **parameter** denilmektedir. Annotation elemanları geri dönüş değeri olan parametresiz metotlar gibi bildirilir. Gövdeleri olmaz, erişim belirleyicileri olmaz (aslında bu elemanlar aşağı seviyede gerçekten metot olarak ele alınır). Attribute'ların default değeri olabilir. Attribute bildiriminin genel biçimi şu şekildedir:

```java
<tür ismi> <attribute ismi>() [default <ilgili türden sabit ifadesi>]
```

Burada, attribute herhangi bir türden olabilir. Bir attribute'un default değeri sabit ifadesi (constant expression) olarak verilmelidir. Bir annotation'ın sentaktik elemana eklenmesinin genel biçimi şu şekildedir:

```java
@<annotation ismi>[([attribute = değer listesi])]
```

Bir annotation, bir sentaktik elemana işaretlendiğinde, annotation'ın attribute'ı yoksa veya tüm attribute'ları default değerlerini almışsa bu durumda ekleme iki biçimden biriyle yapılabilir:

```java
@<annotation ismi>
```
ya da 
```java
@<annotation ismi>()
```


Bu iki biçim tamamen aynı anlamdadır. Bir annotation'ın hiç attribute'u olmayabilir. Bir attribute ekleme sırasında attribute ismine değer verilerek yapılır. Değerler sabit ifadesi olmalıdır. Bir attribute'un türü ne olursa olsun ismi **value** ise, işaretlemede bir tek value attribute'unun değeri verilecekse attribute ismini yazmadan doğrudan değer yazılabilir. Eğer value ile birlikte başka attribute'lara da değerler verilecekse bu durumda value da yazılmalıdır. Bir attribute bir dizi türünden olabilir. Dizi türünden bir attribute için değerler `{}` içerisinde verilmelidir. Eğer bir tane değer verilecekse `{}` yazılmayabilir. Birden fazla değer için `{}` kesinlikle yazılmalıdır.

Bir annotation bir sentaktik elemana default olarak birden fazla işaretlenemez. Birden fazla işaretlenebilen bir annotation (repeatable annotation) bildirimi reflection konusunda ele alınacaktır.

Bir annotation'ın hangi sentaktik elemanlara eklenebileceği `Target` isimli bir annotation ile, annotatation'a eklenerek yapılabilir. `Target` annotation'ının value isimli `ElementType[]` türünden attribute'u vardır. `ElementType` bir enum sınıfıdır ve sabitleri ilgili annotataion'ın eklenebileceği sentaktik elemanları temsil eder. Bir annotation Target annotation'ı ile işaretlenmezse tüm sentaktik elemanlara eklenebilir. Target annotation'ı yalnızca annotation'lara eklenebilen bir annotation'dır. Target annotation'ı için bu durum yine Target annotation'ı eklenerek sağlanmıştır. 

Bir annotation'ın ele alınması anlamında 3 tane kategorisi vardır: **RUNTIME, CLASS, SOURCE**. Bu kategoriye retention denilmektedir. Bir annotation için kategori, `Retention` isimli bir annotation ile belirlenir. Retention annotation'ının `RetentionPolicy` isimli enum sınıfı türünden value isimli bir attribute'u vardır. Kategori RetentionPolicy enum sınıfının sabitleri ile belirlenebilir. Bu sabitler RUNTIME, CLASS ve SOURCE ismindedir. Bu sabitlerin anlamları şu şekildedir:

- **RUNTIME:** Çalışma zamanında da kullanılabilmek tasarlanmış bir annotation belirtir. Bu annotation'lar işaretlendiği sentaktik elemanla birlikte byte code'a da eklenir. Bir sentaktik elemanın RUNTIME annotation ile işaretlenmiş olup olmadığına çalışma zamanında nasıl bakılacağı `reflection` konusunda ele alınacaktır.

- **CLASS:** Derleme zamanında (ya da kabaca build zamanında) bakılabilen ancak çalışma zamanında bakılamayan annotation belirtir. Bu annotation işaretlendiği sentaktik elemanla birlikte byte code'a yazılır. Bir annotation Retention annotation'ı ile işaretlenmezse default olarak bu kategoride kabul edilir.

- **SOURCE:** Derleyicinin işaretlenen sentaktik elemanla birlikte byte code'a eklemediği bir annotation belirtir. Bu kategorideki annotation'a şüphesiz çalışma zamanında bakılamaz.

**Anahtar Notlar:** `CLASS` ve `SOURCE` annotation'ların nasıl ele alındığı `Java ile Uygulama Geliştirme 2` kursunda incelenecektir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import java.lang.annotation.ElementType;  
import java.lang.annotation.Retention;  
import java.lang.annotation.RetentionPolicy;  
import java.lang.annotation.Target;  

@TheirAnnotation({"ali", " veli", "selami"})  
class Sample {  
    @MyAnnotation(value = 10)  
    @TheirAnnotation("ali")  
    public void foo()  
    {  
        //...  
    }  
  
    @MyAnnotation(value = 12, message = "Annotated by CSD")  
    public void bar()  
    {  
        //...  
    }  
  
    @MyAnnotation(10)  
    public void tar()  
    {  
        //...  
    }  
  
    @YourAnnotation(val = 10)  
    public void car()  
    {  
        //...  
    }  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target({ElementType.TYPE, ElementType.METHOD})  
@interface TheirAnnotation {  
    String [] value();  
}  
  
@interface YourAnnotation {  
    int val();  
}  
  
@interface MyAnnotation {  
    String message() default "";  
    int value() default 0;  
}
```


JavaSE'de bir grup standart annotation bulunur. Bunlardan önemli bazıları şunlardır:

- Target
- Retention
- FunctionalInterface
- Deprecated
- Override
- Repeatable
- SuppressWarnings
- Inherited
- Documented
- `...`

FunctionalInterface annotation'ı bir arayüzün fonksiyonel olarak kullanılabileceği durumda işaretlenir. FunctionalInterface  bir RUNTIME annotation'ıdır. Bu annotation ile işaretlenmiş bir arayüzün bir ve yalnız bir tane abstract metodu olmalıdır. Aksi durumda error oluşur. FunctionalInterface bir RUNTIME annotation'ı olmasına karşın derleyici tarafından da dikkate alınır. Örneğin, java.util.function paketi içerisindeki fonksiyonel arayüzler ve Runnable arayüzü bu annotation ile işaretlenmiştir. JavaSE'de (ya da senaryoya göre bir kütüphanede) FunctionalInterface annotation'ı ile işaretlenmemiş ancak bir ve yalnız bir tane abstract metodu olan arayüzler bulunur. Programcı genel olarak şu şekilde düşünmelidir: **FunctionalInterface annotation'ı ile işaretlenmiş bir arayüzün fonksiyonel olarak kullanıldığı durumlar olmalıdır, FunctionalInterface ile işaretlenmemiş ancak bir ve yalnız bir tane abstract metodu bulunan bir arayüzün fonksiyonel kullanımı söz konusu değildir (eğer bir tasarım hatası yoksa).** Bu durumda FunctionalInterface annotation okunabilirliği/algılanabilirliği olumlu anlamda etkiler. Ayrıca FunctionalInterface ile işaretlenmiş arayüzler için derleyici çeşitli optimizasyonlar yapabilmektedir. FunctionalInterface annotation'ının attribute'u yoktur.

Deprecated annotation'ı ile deprecated olan bir sentaktik eleman işaretlenebilir. Deprecated bir RUNTIME annotation'ıdır.  Deprecated bir RUNTIME annotation'ı olmasına karşın derleyici, bazı plugin'ler ve pek çok statik kod analizi aracı tarafından dikkate alınır ve uyarı mesajı verirler. Deprecated annotation'ına Java 9 ile birlikte boolean türden forRemoval ve String türden since attiribute'ları eklenmiştir. forRemoval ile sentaktik elemanın ileride artık olmayacağı (silineceği) true değeri geçilerek belirlenebilir, default değeri false'dur. since ile tipik olarak deprecated olduğu sürüm bilgisi verilir, default değeri boş string'dir. Bazı (ve önemli) statik kod analizi araçları forRemoval'ın true olmasına göre uyarı derecesini (severity) artırabilir. Programcı deprecated olan sentaktik bir eleman için bu annotation mutlaka kullanmalı ve dokümantasyonda genel olarak nedenini ve alternatiflerini belirtmelidir. 

Override bir SOURCE annotation'dır ve yalnızca metot bildirimlerinde kullanılabilir. Bu annotation'ın attribute'u yoktur. Bu annotation işaretlendiği metodun override edilip edilmeyeceğini derleme zamanında kontrol etmek için kullanılır. Bu annotation ile işaretlenmiş metodun taban sınıfta sanal (virtual) karşılığının bulunması gerekir, aksi durumda error oluşur. Override annotation'ı bir metot override edilirken konmalıdır. Özellikle programcının yaptığı değişiklerinin türemiş sınıflarda fark edilebilmesi ve düzeltilmesi için faydalıdır. Ayrıca okunabilirliği/algılanabilirliği artırır. Bununla birlikte derleyici bazı optimizasyonlar da yapabilir. 
##### Logging

Logging, yazılım geliştirmede bir uygulamanın çalışma zamanında meydana gelen hataların, uyarıların, olayların, önemli bilgilerin kayıt altına alınması işlemidir. Programcılar, uygulamanın davranışlarını izelemek, hatalı durumları ele almak (debugging vb.) ve sistemin geçmişte ne yaptığını gözlemlemek için logging kullanılırlar. Logging için gereken nesneleri referansları tipik olarak sınıfın static veri elemanı olarak bildirilirler. Logging işlemlerinde genel olarak `severity` denilen bir seviye kavramı bulunur. Yani log'lar seviyelerine göre sınıflandırılır ve yüksekten düşüğe doğru bir hiyerarşi bulunur. Yani severity bir log'un mantıksal olarak ne kadar kritik olduğu bilgisidir. Genel olarak kullanlan log seviyeleri şunlardır. Seviyeler yüksekten düşüğe doğru yazılmıştır:
1. **FATAL/OFF:** En yüksek seviyedir. Genellikle sistemin çalışmasını durduran hatalar için kullanılır.
2. **ERROR:** Sistemin bir kısmı çalışamaz ya da hatalı olduğu durumlarda kullanılır. 
3. **WARN:** Potansiyel sorunlar için kullanılır.
4. **INFO:** Normal akışa ilişkin bilgilendirme amaçlı kullanılır.
5. **DEBUG:** Geliştirme sırasında detaylı bilgilendirme ile hata ayıklamak için kullanılır
6. **TRACE:** En detaylı seviyedir. Adım adım izlemek için kullanılır
Logging işlemine ilişkin kütüphanelerin ve ortamların kendine özgü log seviyeleri de olabilmektedir. Yukarıda anlatılan seviyeler logging'e ilişkin genel seviyeler olarak düşünülmelidir. Genel olarak log'lar için çeşitli konfigürasyonlarla yönlendirme yapılabilir. Örneğin bazı log'lar stdout'a yazılırken, bazı log'lar dosyaya yazılabilir. Java'da yaygın olarak kullanılan logging mekanizmaları şunlardır: 
- **`java.util.logging`paketi:** JavaSE'de bulunur ve herhangi bir dependency gerektirmez. `Logger` sınıfının `getLogger`isimli factory metodu ile ilgili nesne yaratılabilir. Burada log seviyeleri genel olarak aşağıdaki demo örnekte gösterildiği gibidir:
```java
package org.csystem.app;  
  
import java.util.logging.Logger;  
  
class Application {  
    private static final Logger log = Logger.getLogger(Application.class.getName());  
  
    public static void run(String[] args)  
    {  
        log.severe("SEVERE"); // -> ERRORR/FATAL 
        log.warning("WARNING");  // -> WARN
        log.info("INFO");  // -> INFO
        log.config("CONFIG"); 
        log.fine("FINE");  // -> DEBUG
        log.finer("FINER");  
        log.finest("FINEST");  // -> TRACE
    }  
}
```
- **Apache Log4J/Log4J2:** Çok yaygın olarak kullanılan ve güçlü bir logging mekanizmasına sahip bir ortamdır. Log mesajlarına ilişkin gelişmiş örüntülerin ve konfigürasyonların kullanılmasına olanak sağlar.  Log4j2, Log4J'e göre daha gelişmiş ve daha etkindir. Burada Log4j2 kullanılacaktır. Burada log seviyeleri genel olarak aşağıdaki demo örnekte gösterildiği gibidir:
```java
package org.csystem.app;  

import org.apache.logging.log4j.LogManager;  
import org.apache.logging.log4j.Logger;  
  
class Application {  
    private static final Logger log = LogManager.getLogger(Application.class);  
  
    public static void run(String[] args)  
    {  
        log.fatal("FATAL");  
        log.error("ERROR");  
        log.warn("WARN");  
        log.info("INFO");  
        log.debug("DEBUG");  
        log.trace("TRACE");  
    }  
}
```

Ayrıca Logger sınıfının Level sınıfı parametreli log metotları ile seviyeler ayrıca belirlenebilir. Level sınıfı ile yukarıdaki seviyeler dışında da bazı seviyeler vardır (örneğin, OFF, ALL gibi). 

Aşağıdaki demo örneği inceleyiniz. Sınıfn derlenebilmesi için aşağıdaki dependency'nin eklenmesi gerekir.

```xml
<dependency>  
    <groupId>org.apache.logging.log4j</groupId>  
    <artifactId>log4j-core</artifactId>  
    <version>2.25.3</version>  
</dependency>
```

```java
package org.csystem.app;  

import org.apache.logging.log4j.Level;  
import org.apache.logging.log4j.LogManager;  
import org.apache.logging.log4j.Logger;  
  
class Application {  
    private static final Logger log = LogManager.getLogger(Application.class);  
  
    public static void run(String[] args)  
    {  
        log.log(Level.OFF, "OFF");  
    }  
}
```

Log4J2 ile loglar için `log4j.xml` konfigürasyon dosyası kullanılarak çeşitli belirlemeler yapılabilir. Aşağıdaki örnek log4j.xml dosyasında info ve üstü seviyesindeki log'lar hem dosyaya hem de stdout'a yönlendirilmiştir. Yalnızca debug log'lar stderr'ye yönlendirilmiştir. 

```xml
<!-- log4j.xml -->
<?xml version="1.0" encoding="UTF-8"?>  
<Configuration packages="org.apache.logging.log4j.core">  
    <Appenders>  
        <Console name="ConsoleStdOut" target="SYSTEM_OUT">  
            <PatternLayout pattern="%d{yyyy-MM-dd HH:mm:ss.SSS} [%t] %-5level %logger{36} - %msg%n"/>  
        </Console>  
  
        <Console name="ConsoleStdErr" target="SYSTEM_ERR">  
            <PatternLayout pattern="%d{yyyy-MM-dd HH:mm:ss.SSS} [%t] %-5level %logger{36} - %msg%n"/>  
            <LevelRangeFilter minLevel="DEBUG" maxLevel="DEBUG" onMatch="ACCEPT" onMismatch="DENY"/>  
        </Console>  
  
        <File name="LogAppFile" fileName="logs/app.log">  
            <PatternLayout pattern="%d{yyyy-MM-dd HH:mm:ss.SSS} [%t] %-5level %logger{36} - %msg%n"/>  
        </File>  
    </Appenders>  
  
    <Loggers>  
        <Root level="trace">  
            <AppenderRef ref="ConsoleStdOut" level="info"/>  
            <AppenderRef ref="ConsoleStdErr"/>  
            <AppenderRef ref="LogAppFile" level="info"/>  
        </Root>  
  
    </Loggers>  
</Configuration>
```

Bu dosya uygulama içerisindeki `resources` dizinine eklendiğinde otomatik olarak algılanacaktır.

- **SLF4J (Simple Logging Facade for Java):** 

Aslında bir logging ortamı değildir. Arka planda logging ortamını kullanır. Bu durumda programcı arka plandaki logging ortamını değiştirse bile log'lama kodları bundan etkilenmez. SLF4J ile yine geliştiricileri tarafından tasarlanmış `Logback` denilen bir logging ortamı default olarak kullanılmaktadır. Logback ile de Log4J2'dakine benzer bir XML konfigürasyonu yapılabilmektedir
Aşağıdaki demo örnekte Slf4j ile logback birlikte kullanılmaktadır. Sınıfı derleyebilmek için aşağıdaki dependency'lerin eklenmiş olması gerekir:

```xml
<dependency>  
    <groupId>org.slf4j</groupId>  
    <artifactId>slf4j-api</artifactId>  
</dependency>  
  
<dependency>  
    <groupId>org.slf4j</groupId>  
    <artifactId>slf4j-simple</artifactId>  
    <scope>runtime</scope>  
</dependency>
```

```java
package org.csystem.app;  
  
import org.slf4j.Logger;  
import org.slf4j.LoggerFactory;  
  
class Application {  
    private static final Logger log = LoggerFactory.getLogger(Application.class);  
  
    public static void run(String[] args)  
    {  
        log.error("ERROR");  
        log.warn("WARN");  
        log.info("INFO");  
        log.debug("DEBUG");  
        log.trace("TRACE");  
    }  
}
```

Slf4J ile arka planda Log4J kullanılabilmesi için aşağıdaki iki dependency yeterli olacaktır:

```xml

<dependency>  
    <groupId>org.apache.logging.log4j</groupId>  
    <artifactId>log4j-core</artifactId>  
    <version>2.25.3</version>  
</dependency>

<dependency>  
    <groupId>org.apache.logging.log4j</groupId>  
    <artifactId>log4j-slf4j2-impl</artifactId>  
    <version>2.25.3</version>  
</dependency>
```

Bu dependency ile birlikte Log4J konfigürasyonu SLf4J ile kullanılabilecektir. Şüphesiz zaman içerisinde versiyonlar güncellenecektir.

**Anahtar Notlar:** Yukarıda anlatılan ortamlar dışında da logging ortamları bulunur. Bazıları bazı ortamlar ile birlikte kullanılabilir. Temel hedef benzer olmakla beraber kendine özgü farklılıklar içerebilirler.
##### Lombok

Programcının sürekli olarak yazması gereken (boilerplate code) kod genel parçalarının build aşamasında üretilmesini sağlayan bir plugin'dir. Lombok ile getter, setter, ctor gibi kodlar da üretilebilmektedir. Lombok genel olarak SOURCE retention'ınına sahip annotation'lara sahiptir. Dolayısıyla üretilen koda bir maliyetli genel olarak yoktur. Lombok kullanılabilmesi için aşağıdaki dependency ve plugin'ler `pom.xml` dosyasına eklenmelidir.

```xml
<!-- Dependency -->
<dependency>  
    <groupId>org.projectlombok</groupId>  
    <artifactId>lombok</artifactId>  
</dependency>
```
```xml
<!-- Plugin -->
<plugin>  
    <groupId>org.apache.maven.plugins</groupId>  
    <artifactId>maven-compiler-plugin</artifactId>  
    <configuration>  
        <annotationProcessorPaths>  
            <path>  
                <groupId>org.projectlombok</groupId>  
                <artifactId>lombok</artifactId>  
            </path>  
        </annotationProcessorPaths>  
    </configuration>  
</plugin>
```

Lombok ile çok kullanılan logging ortamları için Logger türden static veri elemanı bildirimi build aşamasında annotation ile yapılabilmektedir. Buna göre `java.util.logging` için `Log`, `Log4j` için `Log4j`, `Log4j2` için `Log4j2` ve `Slf4J` için `Slf4j` annotation'ları kullanılabilir. Lombok'a ilişkin diğer annotation'lar projeler içerisinde ele alınacaktır.
##### Temel Reflection İşlemleri

Java derleyicisi byte code'a metadata denilen bilgiler yazar. Örneğin, bir sınıfın veri elemanları, bunların isimleri, erişim belirleyicileri, static olup olmamaları ve türleri gibi bilgiler byte code içerisinde bulunur. Benzer şekilde sınıfın diğer elemanlarına ilişkin bilgiler de bulunur. Reflection, çalışma zamanında metadata'ya göre işlem yapmaktır. Örneğin, bir metodun bir sınıf içerisinde yazılıp yazılmadığı kontrol edilerek (override ile karıştırmayınız) yazılmışsa çağrılması sağlanabilir ya da örneğin bir framework bir sınıfın bir annotation ile işaretlenmiş metotlarını elde edip gereken yerde çağırabilir. Reflection kullanılarak çalışma zamanında sınıfın private bölümüne de erişilebilir.

Reflection'ın en temel sınıfı `java.lang.Class<T>` isimli sınıftır. **Java'da çalışma zamanında kullanılan her tür için (temel türler de dahil) bir Class nesnesi yaratılır. Yani kullanılan her türe karşılık bir Class nesne vardır.** Java programcısı çalışma zamanında ilgili türe ilişkin `Class` nesnesinin referansını elde ederek reflection işlemlerini yapabilir. Bu nesneler JVm tarafından optimize bir biçimde yaratılır yani genel olarak kullanılmayan türler için `Class` nesneleri yaratılmaz. 

Bir türe ilişkin `Class` nesnesinin referansı 3 biçimde elde edilebilir:
1. Tür ismi ve nokta operatörü ile birlikte **class** anahtar sözcüğü kullanılarak. Buna `class expression` denir
2. `Class` sınıfının static `forName` metodu ile
3. `Object` sınıfının `getClass` metodu ile

Bu 3 yöntem birbirine alternatif değildir. Duruma göre bir tanesi tercih edilir. `Class` sınıfının `getName` metodu ile türün `fully qualified` ismi string olarak elde edilebilir. 

Aşağıdaki demo örnekte class expression kullanılarak ilgili türlerin `Class` nesnelerinin referansları elde edilmiştir.

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var clsInt = int.class;  
        var clsDouble = double.class;  
        var clsString = String.class;  
        var clsStringUtil = StringUtil.class;  
        var clsIntArray = int[].class;  
        var clsStringArray = String[].class;  
  
        log.info("Name:{}", clsInt.getName());  
        log.info("Name:{}", clsDouble.getName());  
        log.info("Name:{}", clsString.getName());  
        log.info("Name:{}", clsStringUtil.getName());  
        log.info("Name:{}", clsIntArray.getName()); //[I  
        log.info("Name:{}", clsStringArray.getName()); //[Ljava/lang/String;  
    }  
}
```

Burada temel türlere ilişkin Class sınıfının açılımı ne olacaktır? Bu açılım doğrudan iki şekilde yazılabilir: `Class<?>`, `Class <sarmalayan sınıf>`. Burada istisna bir durum olarak temel bir türe ilişkin `Class` nesnesinin referansı `Class` sınıfının ilgili temel türün sarmalayan sınıfı açılımını doğrudan atanabilir. Anımsanacağı gibi generic açılımlarda `?` (wildcard) `any type`anlamına gelir ve genel olarak açılıma ilişkin türün derleme zamanında önemsiz olduğu yani kullanılmadığı ama açılımın da gerektiği durumlarda kullanılır. 

Class sınıfının static forName metodu parametresi ile aldığı UDT ismine ilişkin tür varsa (yani çalışma zamanında bu tür biliniyorsa) ona ilişkin `Class` nesnesinin referansına geri döner, yoksa `ClassNotFoundException` fırlatır. Bu metot ile temel bir türe ilişkin `Class` nesnesinin referansı elde edilemez. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            try {  
                var clsName = Console.read("Input class name:");  
                if ("exit".equals(clsName))  
                    break;  
                var cls = Class.forName(clsName);  
  
                log.info("Name: {}", cls.getName());  
            } catch (ClassNotFoundException e) {  
                log.error("Class not found:{}", e.getMessage());  
            }  
        }  
    }  
}
```

`Object` sınıfının `getClass` metodu referansın dinamik türüne ilişkin `Class` nesnesinin referansına geri döner.

```java
package org.csystem.app.generator;  
  
import org.csystem.math.Complex;  
import org.csystem.math.geometry.AnalyticalCircle;  
import org.csystem.math.geometry.Circle;  
import org.csystem.math.geometry.Point;  
import org.csystem.util.string.StringUtil;  
  
import java.util.Random;  
import java.util.random.RandomGenerator;  
  
public class ObjectArrayGenerator {  
    private final RandomGenerator m_randomGenerator = new Random();  
  
  
    private Object createObject()  
    {  
        return switch (m_randomGenerator.nextInt(0, 10)) {  
            case 0 -> Point.createCartesian(m_randomGenerator.nextDouble(-100, 100), m_randomGenerator.nextDouble(-100, 100));  
            case 1 -> new Complex(m_randomGenerator.nextDouble(-10, 10), m_randomGenerator.nextDouble(-10, 10));  
            case 2 -> new Circle(m_randomGenerator.nextInt(0, 10));  
            case 3 -> new AnalyticalCircle(m_randomGenerator.nextInt(0, 10), m_randomGenerator.nextInt(-100, 100), m_randomGenerator.nextInt(-100, 100));  
            case 4 -> StringUtil.randomTextEN(m_randomGenerator, m_randomGenerator.nextInt(5, 16));  
            case 5 -> m_randomGenerator.nextInt(-128, 128);  
            case 6 -> (char)((m_randomGenerator.nextBoolean() ? 'A' : 'a') + m_randomGenerator.nextInt(26));  
            case 7 -> m_randomGenerator.nextDouble();  
            case 8 -> m_randomGenerator.nextBoolean();  
            default -> new Random();  
        };  
    }  
  
    public Object [] createObjectArray(int count)  
    {  
        var objects = new Object[count];  
  
        for (var i = 0; i < count; ++i)  
            objects[i] = createObject();  
  
        return objects;  
    }  
}
```


```java
package org.csystem.app.generator;  
  
import org.csystem.math.Complex;  
import org.csystem.math.geometry.AnalyticalCircle;  
import org.csystem.math.geometry.Circle;  
import org.csystem.math.geometry.Point;  
import org.csystem.util.string.StringUtil;  
  
import java.util.Random;  
import java.util.random.RandomGenerator;  
  
public class ObjectArrayGenerator {  
    private final RandomGenerator m_randomGenerator = new Random();  
  
  
    private Object createObject()  
    {  
        return switch (m_randomGenerator.nextInt(0, 10)) {  
            case 0 -> Point.createCartesian(m_randomGenerator.nextDouble(-100, 100), m_randomGenerator.nextDouble(-100, 100));  
            case 1 -> new Complex(m_randomGenerator.nextDouble(-10, 10), m_randomGenerator.nextDouble(-10, 10));  
            case 2 -> new Circle(m_randomGenerator.nextInt(-10, 10));  
            case 3 -> new AnalyticalCircle(m_randomGenerator.nextInt(-10, 10), m_randomGenerator.nextInt(-100, 100), m_randomGenerator.nextInt(-100, 100));  
            case 4 -> StringUtil.randomTextEN(m_randomGenerator, m_randomGenerator.nextInt(5, 16));  
            case 5 -> m_randomGenerator.nextInt(-128, 128);  
            case 6 -> (char)((m_randomGenerator.nextBoolean() ? 'A' : 'a') + m_randomGenerator.nextInt(26));  
            case 7 -> m_randomGenerator.nextDouble();  
            case 8 -> m_randomGenerator.nextBoolean();  
            default -> new Random();  
        };  
    }  
  
    public Object [] createObjectArray(int count)  
    {  
        var objects = new Object[count];  
  
        for (var i = 0; i < count; ++i)  
            objects[i] = createObject();  
  
        return objects;  
    }  
}
```

`Class` sınıfının `getDeclaredXXXs`  metotları ile ilgili türün tüm elemanlarına ilişkin bilgiler elde edilebilir.  Bu metotlar ile sınıfın tüm bölümlerindeki (public, no-modifier, protected, private) elemanlara ilişkin bilgiler elde edilebilir. Bu metotlar ile taban sınıfın hiç bir bölümüne ilişkin bilgi elde edilemez. Bu metotlar ilgili elemana ilişkin metadata'yı temsil eden sınıf türünden dizi referansına geri dönerler. Örneğin, `getDeclaredMethods` metodu `Method []` türüne geri döner. Method sınıfı bir metoda ilişkin metadata'yı elde etmek için kullanılır. Bu metot ile elde edilmek istenen eleman ilgili türde yoksa length'i sıfır olan bir dizi referansı elde edilir. `Class` ` sınıfının getXXXs` metotları ile taban sınıfın da dahil olmak üzere tüm elemanlara ilişkin bilgi elde edilebilir. Taban sınıfın yalnızca public bölümüne ilişkin bilgiler elde edilebilir. İlgili sınıfın da yalnızca public bölümüne ilişkin elemanlar elde edilebilir. Bu metotların sonunda `s` olmayanları aldıkları parametrelere ilişkin spesifik bir elemanın bilgisini elde etmek için kullanılabilir.

Aşağıdaki demo örnekte singleton olarak tasarlanmış bir sınıfın ctor'una çalışma zamanında erişilip nesne yaratılmıştır. Sınıfın lazy implementation olarak yazıldığına dikkat ediniz

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
import java.lang.reflect.InvocationTargetException;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            var cls = Singleton.class;  
            var ctor = cls.getDeclaredConstructor(int.class);  
  
            ctor.setAccessible(true);  
            var s = ctor.newInstance(10);  
  
            ctor.setAccessible(false);  
  
            log.info("Value:{}", s.getValue());  
        }  
        catch (NoSuchMethodException e) {  
            log.error("No such constructor");  
        }  
        catch (InvocationTargetException | InstantiationException | IllegalAccessException | IllegalArgumentException e) {  
            log.error("Exception occurred:{}, Message:{}", e.getClass().getSimpleName(), e.getMessage());  
        }  
    }  
}  
  
class Singleton {  
    private static Singleton ms_instance;  
    private int m_value;  
  
    private Singleton()  
    {  
        //...  
    }  
  
    private Singleton(int value)  
    {  
        m_value = value;  
    }  
  
    public static Singleton getInstance()  
    {  
        return getInstance(0);  
    }  
  
    public static Singleton getInstance(int x)  
    {  
        if (ms_instance == null)  
            ms_instance = new Singleton(x);  
  
        return ms_instance;  
    }  
  
    public int getValue()  
    {  
        return m_value;  
    }  
  
    public void setValue(int value)  
    {  
        m_value = value;  
    }  
}
```

Aşağıdaki demo örnekte kullanılan flag değerine erişilmiş ve yine nesne yaratılabilmiştir.

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
import java.lang.reflect.InvocationTargetException;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            var cls = Singleton.class;  
            var clsCreatedFlag = cls.getDeclaredField("ms_created");  
            var ctor = cls.getDeclaredConstructor();  
            clsCreatedFlag.setAccessible(true);  
            clsCreatedFlag.set(null, false);  
            clsCreatedFlag.setAccessible(false);  
            ctor.setAccessible(true);  
            var s = ctor.newInstance();  
            ctor.setAccessible(false);  
  
            s.setValue(10);  
  
            log.info("Value:{}", s.getValue());  
        }  
        catch (NoSuchMethodException e) {  
            log.error("No such constructor");  
        }  
        catch (NoSuchFieldException e) {  
            log.error("No such field: {}", e.getMessage());  
        }  
        catch (InvocationTargetException | InstantiationException | IllegalAccessException | IllegalArgumentException e) {  
            log.error("Exception occurred:{}, Message:{}{}", e.getClass().getSimpleName(), e.getMessage(), e.getCause() != null ? "Cause Message: " + e.getCause().getMessage() : "");  
        }  
    }  
}  
  
class Singleton {  
    public static final Singleton INSTANCE = new Singleton();  
    private static boolean ms_created;  
    private int m_value;  
  
    private Singleton()  
    {  
        if (ms_created)  
            throw new UnsupportedOperationException("Can not instantiate Singleton object");  
  
        ms_created = true;  
    }  
  
    public int getValue()  
    {  
        return m_value;  
    }  
  
    public void setValue(int value)  
    {  
        m_value = value;  
    }  
}
```

Aşağıdaki demo örnekte enum sınıfı kullanıldığından programcı reflection kullanarak bile nesne yaratamaz

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
import java.lang.reflect.InvocationTargetException;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            var cls = Singleton.class;  
            var ctor = cls.getDeclaredConstructor();  
  
            ctor.setAccessible(true);  
            var s = ctor.newInstance();  
            ctor.setAccessible(false);  
  
            s.setValue(10);  
  
            log.info("Value:{}", s.getValue());  
        }  
        catch (NoSuchMethodException e) {  
            log.error("No such constructor");  
        }  
        catch (InvocationTargetException | InstantiationException | IllegalAccessException | IllegalArgumentException e) {  
            log.error("Exception occurred:{}, Message:{}{}", e.getClass().getSimpleName(), e.getMessage(), e.getCause() != null ? "Cause Message: " + e.getCause().getMessage() : "");  
        }  
    }  
}  
  
enum Singleton {  
    INSTANCE;  
    private int m_value;  
      
    public int getValue()  
    {  
        return m_value;  
    }  
  
    public void setValue(int value)  
    {  
        m_value = value;  
    }  
}
```

**Yukarıdaki singleton sınıfları reflection işlemlerini göstermek için yazılmıştır. Pratikte eager implementation'da hiç nesne yaratılamasın diye enum sınıfı kullanılmaz, enum sınıfı okunabilirliği/algılanabilirliği artırmak için singleton'ın eager implementation'ı için kullanılır. Demo örneklerde reflection'ın nasıl kullanıldığına odaklanınız.**

Aşağıdaki ReflectionUtil sınıfını ve test kodlarını inceleyiniz. 

```java
package org.csystem.reflect;  
  
import java.lang.reflect.Field;  
import java.lang.reflect.Method;  
import java.lang.reflect.Modifier;  
  
public final class ReflectionUtil {  
    private ReflectionUtil()  
    {  
        throw new UnsupportedOperationException("Utility class");  
    }  
  
    @FunctionalInterface  
    public interface IMethodCallback {  
        void doWith(Method method) throws Exception;  
    }  
  
    @FunctionalInterface  
    public interface IMethodFilter {  
        boolean matches(Method method) throws Exception;  
    }  
  
    @FunctionalInterface  
    public interface IFieldCallback {  
        void doWith(Field field) throws Exception;  
    }  
  
    @FunctionalInterface  
    public interface IFieldFilter {  
        boolean matches(Field field) throws Exception;  
    }  
  
    private static String join(Class<?>[] classes)  
    {  
        var sb = new StringBuilder();  
  
        for (var cls : classes)  
            sb.append(cls.getTypeName()).append(", ");  
  
        return sb.substring(0, sb.length() - 2);  
    }  
  
    public static String getMethodPrototypeAsString(Method method)  
    {  
        var sb = new StringBuilder();  
        var modifiers = method.getModifiers();  
        var clsParameters = method.getParameterTypes();  
        var strParams = clsParameters.length != 0 ? join(clsParameters) : "";  
        var clsExceptions = method.getExceptionTypes();  
        var strExceptions =  clsExceptions.length != 0 ? " throws " + join(clsExceptions) : "";  
  
        sb.append(Modifier.toString(modifiers))  
                .append(' ')  
                .append(method.getReturnType().getTypeName())  
                .append(' ')  
                .append(method.getName()).append('(')  
                .append(strParams)  
                .append(')')  
                .append(strExceptions);  
  
        return sb.toString();  
    }  
  
    public static String getFieldDeclerationAsString(Field field)  
    {  
        var sb = new StringBuilder();  
        var modifiers = field.getModifiers();  
  
        sb.append(Modifier.toString(modifiers))  
                .append(' ')  
                .append(field.getType().getTypeName())  
                .append(' ')  
                .append(field.getName());  
  
        return sb.toString();  
    }  
  
    public static void doWithMethods(Class<?> cls, IMethodCallback methodCallback, IMethodFilter methodFilter)  
    {  
        try {  
            for (var method : cls.getMethods())  
                if (methodFilter.matches(method))  
                    methodCallback.doWith(method);  
        }  
        catch (Exception e) {  
            throw new RuntimeException(e);  
        }  
    }  
  
    public static void doWithMethods(Class<?> cls, IMethodCallback methodCallback)  
    {  
        try {  
            for (var method : cls.getMethods())  
                methodCallback.doWith(method);  
        }  
        catch (Exception e) {  
            throw new RuntimeException(e);  
        }  
    }  
  
    public static void doWithDeclaredMethods(Class<?> cls, IMethodCallback methodCallback, IMethodFilter methodFilter)  
    {  
        try {  
            for (var method : cls.getDeclaredMethods())  
                if (methodFilter.matches(method))  
                    methodCallback.doWith(method);  
        }  
        catch (Exception e) {  
            throw new RuntimeException(e);  
        }  
    }  
  
    public static void doWithDeclaredMethods(Class<?> cls, IMethodCallback methodCallback)  
    {  
        try {  
            for (var method : cls.getDeclaredMethods())  
                methodCallback.doWith(method);  
        }  
        catch (Exception e) {  
            throw new RuntimeException(e);  
        }  
    }  
  
    public static void doWithFields(Class<?> cls, IFieldCallback fieldCallback, IFieldFilter fieldFilter)  
    {  
        try {  
            for (var method : cls.getFields())  
                if (fieldFilter.matches(method))  
                    fieldCallback.doWith(method);  
        }  
        catch (Exception e) {  
            throw new RuntimeException(e);  
        }  
    }  
  
    //...  
  
    public static Method findDeclaredMethod(Class<?> cls, String name)  
    {  
        Method method = null;  
  
        try {  
            method = cls.getDeclaredMethod(name);  
        }  
        catch (NoSuchMethodException ignore) {  
  
        }  
  
        return method;  
    }  
  
    public static Method findMethod(Class<?> cls, String name)  
    {  
        Method method;  
  
        try {  
            method = cls.getMethod(name);  
        }  
        catch (NoSuchMethodException ignore) {  
            method = findDeclaredMethod(cls, name);  
        }  
  
        return method;  
    }  
  
    public static Method findDeclaredMethod(Class<?> cls, String name, Class<?>...paramTypes)  
    {  
        Method method = null;  
  
        try {  
            method = cls.getDeclaredMethod(name, paramTypes);  
        }  
        catch (NoSuchMethodException ignore) {  
  
        }  
  
        return method;  
    }  
  
    public static Method findMethod(Class<?> cls, String name, Class<?>...paramTypes)  
    {  
        Method method;  
  
        try {  
            method = cls.getMethod(name, paramTypes);  
        }  
        catch (NoSuchMethodException ignore) {  
            method = findDeclaredMethod(cls, name, paramTypes);  
        }  
  
        return method;  
    }  
  
    public static Field findDeclaredField(Class<?> cls, String name)  
    {  
        Field field = null;  
  
        try {  
            field = cls.getDeclaredField(name);  
        }  
        catch (NoSuchFieldException ignore) {  
  
        }  
  
        return field;  
    }  
  
    public static Field findField(Class<?> cls, String name)  
    {  
        Field field;  
  
        try {  
            field = cls.getField(name);  
        }  
        catch (NoSuchFieldException ignore) {  
            field = findDeclaredField(cls, name);  
        }  
  
        return field;  
    }  
}
```
###### Repeatable Annotation

Bir annotation default olarak bir sentaktik elemana birden fazla işaretlenemez. Bir annotation'ın birden fazla işaretlenebilmesi için (repeatable) aşağıdaki adımlardan geçilmesi gerekir:
1. Annotation, `Repeatable` annotation'ı ile işaretlenir. Repeatable annotation'ının value attribute'u Class sınıfının bir annotation açılımı türündendir. value attribute'una tipik bir `class expression` olur.
2. Repeatable annotation'ının value attribute'una verilen annotation'ın Repeatable ile işaretlenen annotation dizi türünden value isimli attribute'u olmalıdır. 

Repeatable olarak işaretlenen annotation ile Repeatable annotation'ına verilen annotation'ın Target ve Retention'ları nasıl olmalıdır? Genel olarak aynı yapılsa da, Repeatable annotation'ına verilen annotation'ın Target kümesi, Repeatable annotation'ı ile işaretlenen annotation'ın Target bilgilerinin bir alt kümesi olması gerekir. Repeatable annotation'ı ile işaretlenen annotation'ın Repeatable annotation'ına verilen annotation'dan daha az erişilir olabilir. Bu anlamda retention için en yükseğinden düşüğüne doğru şu erişilebilirlik hiyerarşisi söylenebilir: 
1. RUNTIME 
2. CLASS 
3. SOURCE 

Tüm bu detaylara karşın pratikte (best practice) Target ve Retention bilgileri genel olarak aynı olur. Repeatable bir annotation ile birden fazla işaretleme işlemi, o repeatable annotation'a işaretlenen Repeatable annotation'ına verilen annotation ile de yapılabilir. Bunlar tamamen aynı anlamdadır.

Aşağıdaki demo örnekte `RUNTIME` annotation'lar çalışma zamanında elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.lang.annotation.*;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var clsSample = Sample.class;  
  
        log.info("All annotations:");  
  
        for (Annotation annotation : clsSample.getDeclaredAnnotations())  
            log.info(annotation.getClass().getTypeName());  
  
        MyAnnotation [] myAnnotations = clsSample.getDeclaredAnnotationsByType(MyAnnotation.class);  
  
        log.info("@MyAnnotation status:");  
        if (myAnnotations.length != 0)  
            for (MyAnnotation myAnnotation : myAnnotations)  
                log.info("value:{}, message:{}", myAnnotation.value(), myAnnotation.message());  
        else  
            log.info("Not annotated with @MyAnnotation");  
  
        for (var method : clsSample.getDeclaredMethods()) {  
            var commands = method.getDeclaredAnnotationsByType(Command.class);  
  
            if (commands.length != 0) {  
                log.info("{} method annotated with @Command", method.getName());  
                for (var command : commands)  
                    log.info("value:{}", command.value());  
            }  
            else  
                log.info("{} method not annotated with @Command", method.getName());  
        }  
    }  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@Repeatable(MyAnnotations.class)   
@interface MyAnnotation {  
    int value() default 0;  
    String message() default "default message";  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@interface MyAnnotations {  
    MyAnnotation[] value();  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@interface YourAnnotation {  
    //...  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@MyAnnotation(value = 45, message = "Manisa")  
@interface TheirAnnotation {  
    //...  
}  
  
@MyAnnotation(67)  
@MyAnnotation(value = 34, message = "istanbul")  
@YourAnnotation  
@TheirAnnotation  
@Slf4j  
class Sample {  
    @Command("test")  
    @Command  
    @Command("foo")  
    public void foo()  
    {  
        //...  
    }  
  
    @Commands({@Command, @Command("mest")})  
    public void bar()  
    {  
        //...  
    }  
  
    public void tar()  
    {  
        //...  
    }  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target({ElementType.METHOD})  
@Repeatable(Commands.class)  
@interface Command {  
    String value() default "";  
}  
@Retention(RetentionPolicy.RUNTIME)  
@Target({ElementType.METHOD})  
@interface Commands {  
    Command [] value();  
}
```

Aşağıdaki demo örnekte `ReflectionUtil` sınıfı kullanılmıştır

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.reflect.ReflectionUtil;  
  
import java.lang.annotation.*;  
import java.lang.reflect.Method;  
  
@Slf4j  
class Application {  
    private static void methodCallback(Method method)  
    {  
        var commands = method.getDeclaredAnnotationsByType(Command.class);  
  
        if (commands.length != 0) {  
            log.info("{} method annotated with @Command", method.getName());  
            for (var command : commands)  
                log.info("value:{}", command.value());  
        }  
        else  
            log.info("{} method not annotated with @Command", method.getName());  
    }  
  
    public static void run(String[] args)  
    {  
        var clsSample = Sample.class;  
  
        log.info("All annotations:");  
  
        for (Annotation annotation : clsSample.getDeclaredAnnotations())  
            log.info(annotation.getClass().getTypeName());  
  
        MyAnnotation [] myAnnotations = clsSample.getDeclaredAnnotationsByType(MyAnnotation.class);  
  
        log.info("@MyAnnotation status:");  
        if (myAnnotations.length != 0)  
            for (MyAnnotation myAnnotation : myAnnotations)  
                log.info("value:{}, message:{}", myAnnotation.value(), myAnnotation.message());  
        else  
            log.info("Not annotated with @MyAnnotation");  
  
        ReflectionUtil.doWithDeclaredMethods(clsSample, Application::methodCallback);  
    }  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@Repeatable(MyAnnotations.class)  
@interface MyAnnotation {  
    int value() default 0;  
    String message() default "default message";  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@interface MyAnnotations {  
    MyAnnotation[] value();  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@interface YourAnnotation {  
    //...  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target(ElementType.TYPE)  
@MyAnnotation(value = 45, message = "Manisa")  
@interface TheirAnnotation {  
    //...  
}  
  
@MyAnnotation(67)  
@MyAnnotation(value = 34, message = "istanbul")  
@YourAnnotation  
@TheirAnnotation  
@Slf4j  
class Sample {  
    @Command("test")  
    @Command  
    @Command("foo")  
    public void foo()  
    {  
        //...  
    }  
  
    @Commands({@Command, @Command("mest")})  
    public void bar()  
    {  
        //...  
    }  
  
    public void tar()  
    {  
        //...  
    }  
}  
  
@Retention(RetentionPolicy.RUNTIME)  
@Target({ElementType.METHOD})  
@Repeatable(Commands.class)  
@interface Command {  
    String value() default "";  
}  

@Retention(RetentionPolicy.RUNTIME)  
@Target({ElementType.METHOD})  
@interface Commands {  
    Command [] value();  
}
```

**Sınıf Çalışması:** [CSDFramework](https://github.com/oguzkaran/JavaApp1-Aug-2025/tree/main/src/Libraries/CSDFrameworkLibs) framework'ünü ve  [DemoRuntimePluginApp](https://github.com/oguzkaran/JavaApp1-Aug-2025/tree/main/src/Projects/004-DemoRuntimePluginApp) uygulamasını inceleyiniz.

**Sınıf Çalışması:** [CSDFramework](https://github.com/oguzkaran/JavaApp1-Aug-2025/tree/main/src/Libraries/CSDFrameworkLibs) framework'ünü ve  [DemoCommandPromptApp](https://github.com/oguzkaran/JavaApp1-Aug-2025/tree/main/src/Projects/005-DemoCommandPromptApp) uygulamasını inceleyiniz.

**Anahtar Notlar:** Reflection, göreli yavaş bir işlemdir. Programcının reflection kullanması için bir gerekçesi olmalıdır. Reflection dışındaki bir çözüm yerine reflection kullanmak performansı olumsuz etkileyebilir.
##### Optional Sınıfları

Programlamada sıklıkla karşımıza çıkan bir durum vardır: Bir koşul sağlandığında bir bilgiye elde etmek isteriz. Örneğin, T.C. Kimlik numarasına bir kişinin bilgilerini veren bir metot yazacak olalım. Bu metot parametre olarak aldığı kimlik numarasında bir kişi olmadığı durumda ne dönecektir? Şüphesiz, böylesi bir metot muhtemel bir sınıf türünden referansa geri dönecektir. Bu durumda bulunamadığı koşulda `null` adrese geri dönülebilir. Ancak `null` adrese geri dönülmesi metodu çağıran programcı açısından fark edilmeden kullanımda `NullPointerException` oluşumuna da yol açabilecektir. Yine örneğin bir metot exception fırlatmadan yazıyı sayıya çevirmek isterse, geri dönüş değeri olarak ne dönecektir? Eğer `int` türüne geri dönerse geçersiz değer için hangi değere geri dönecektir? Şüphesiz, bu metot `Integer` referansına geri dönebilir ve dönüştürülememesi durumunda `null` değere geri döner. Bu da görece olarak okunabilir **olmaz**. Üstelik yine `null` adres döndürülmüş olur. Yine örneğin, bir kişinin adı, ikinci adı ve soyadı bilgileri tutulduğunda ikinci adı olmayan kişiler için bu bilgi `null` olarak veya boş string tutulabilir. Bu da yine iyi bir tasarım **değildir**.

 Programlamada böylesi durumlarda genel adı **nullable type** olan (buradaki null terimi null adres anlamında değildir. Olmama kavramını temsil eder) **optional** sınıfları kullanılabilir. `Java 8` ile birlikte 4 tane optional sınıfı JavaSE'ye eklenmiştir:

```java
Optional<T>
OptionalInt
OptionalDouble
OptionalLong
```

Optional sınıflarının `empty` metotları, boş bir optional oluşturmak için kullanılır.

Optional sınıflarının ctor'ları private'dır. Optional sınıflarının `of` metotları ile dolu bir optional, ilgili değer verilerek yaratılabilir.

Optional sınıflarının `getXXX` metotları ile ilgili optional nesnesi içerisindeki veri elde edilebilir. Boş bir optional nesnesi için `getXXX` metotları `NoSuchElementException` fırlatırlar.
 
 Optional sınıflarının `isPresent` isimli metodu ile nesnenin dolu olup olmadığı test edilebilir. `Optional` sınıflarının `isEmpty` isimli metodu ile nesnenin boş olup olmadığı test edilebilir. `isEmpty` metodu `Java 11` ile eklenmiştir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var count = Console.readInt("Input count:");  
  
            if (count <= 0)  
                break;  
  
            var origin = Console.readInt("Origin:");  
            var bound = Console.readInt("Bound:");  
            var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
            var optInt = generator.findFirst(NumberUtil::isPrime);  
  
            if (optInt.isPresent())  
                log.info("First prime number:{}", optInt.getAsInt());  
            else  
                log.info("Not any prime number generated");  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var count = Console.readInt("Input count:");  
  
            if (count <= 0)  
                break;  
  
            var origin = Console.readInt("Origin:");  
            var bound = Console.readInt("Bound:");  
            var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
            var optInt = generator.findFirst(NumberUtil::isPrime);  
  
            if (optInt.isEmpty())  
                log.info("Not any prime number generated");  
            else  
                log.info("First prime number:{}", optInt.getAsInt());  
        }  
    }  
}
```

Optional sınıflarının `ifPresent` metodu **bir callback** alır ve eğer optional dolu ise callback'i çağırır. `ifPresentOrElse` metodu **iki tane callback** alır birinci callback dolu ise çağrılır, ikinci callback ise boş ise çağrılır. Optional sınıflarının `ifPresentOrElse` metodu `Java 9` ile eklenmiştir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var count = Console.readInt("Input count:");  
  
            if (count <= 0)  
                break;  
  
            var origin = Console.readInt("Origin:");  
            var bound = Console.readInt("Bound:");  
            var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
            var optInt = generator.findFirst(NumberUtil::isPrime);  
  
            optInt.ifPresentOrElse(v -> log.info("First prime number:{}", v), () -> log.info("Not any prime number generated"));  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var count = Console.readInt("Input count:");  
  
            if (count <= 0)  
                break;  
  
            var origin = Console.readInt("Origin:");  
            var bound = Console.readInt("Bound:");  
            var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
            var optInt = generator.findFirst(NumberUtil::isPrime);  
  
            optInt.ifPresent(v -> log.info("First prime number:{}", v));  
        }  
    }  
}
```


`Optional` sınıflarının `orElse` metodu optional dolu ise içerisindeki değeri, boş ise parametresi ile aldığı değeri döndürür. `orElseThrow` metodunun parametresiz overload'u boş bir optional için `NoSuchElementException` fırlatır. `orElseThrow` metodunun `Supplier<? extends Throwable>` parametreli overload'u ile istenilen bir exception sınıfının fırlatılması sağlanabilir. orElseGet metodu optional'ın boş olması durumunda değerin elde edileceği supplier'ı callback olarak alır. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var count = Console.readInt("Input count:");  
  
            if (count <= 0)  
                break;  
  
            var generator = new RandomIntGenerator(new Random(), count, 1, 97);  
            var optInt = generator.findFirst(NumberUtil::isPrime);  
  
            log.info("Value:{}", optInt.orElse(97));  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.NoSuchElementException;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            try {  
                var count = Console.readInt("Input count:");  
  
                if (count <= 0)  
                    break;  
  
                var generator = new RandomIntGenerator(new Random(), count, 1, 97);  
                var optInt = generator.findFirst(NumberUtil::isPrime);  
  
                log.info("First prime number:{}", optInt.orElseThrow());  
            }  
            catch (NoSuchElementException ignore) {  
                log.info("Not any prime number generated");  
            }  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.InputMismatchException;  
import java.util.NoSuchElementException;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            try {  
                var count = Console.readInt("Input count:");  
  
                if (count <= 0)  
                    break;  
  
                var generator = new RandomIntGenerator(new Random(), count, 1, 97);  
                var optInt = generator.findFirst(NumberUtil::isPrime);  
  
                log.info("First prime number:{}", optInt.orElseThrow(InputMismatchException::new));  
            }  
            catch (InputMismatchException ignore) {  
                log.info("Not any prime number generated");  
            }  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.InputMismatchException;  
import java.util.NoSuchElementException;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            try {  
                var count = Console.readInt("Input count:");  
  
                if (count <= 0)  
                    break;  
  
                var generator = new RandomIntGenerator(new Random(), count, 1, 97);  
                var optInt = generator.findFirst(NumberUtil::isPrime);  
  
                log.info("First prime number:{}", optInt.orElseThrow((() -> new InputMismatchException("Not any prime number generated"))));  
            }  
            catch (InputMismatchException e) {  
                log.info(e.getMessage());  
            }  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.random.RandomIntGenerator;  
import org.csystem.util.numeric.NumberUtil;  

import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        while (true) {  
            var count = Console.readInt("Input count:");  
  
            if (count <= 0)  
                break;  
  
            var generator = new RandomIntGenerator(new Random(), count, 1, 97);  
            var optInt = generator.findFirst(NumberUtil::isPrime);  
  
            var value = optInt.orElseGet(() -> new Random().nextInt(200, 500));  
  
            log.info("value:{}", value);  
        }  
    }  
}
```

`Optional<T>` sınıfının `or` metodu, optional boş ise parametresi ile aldığı callback'den elde edilen `Optional<T>`'ye geri döner.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.ComplexUtil;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Optional;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var factory = new RandomComplexFactory(new Random());  
        var count = Console.readUInt("Input count:");  
        var lengthThreshold = Console.readUInt("Input threshold:");  
  
        var zs = factory.createRandom(count, -10, 11);  
  
        for (var z : zs)  
            Console.write("%s ", z);  
  
        Console.writeLine();  
  
        var optComplex = ComplexUtil.findFirst(zs, z -> z.getLength() > lengthThreshold);  
  
        optComplex.or(() -> Optional.of(new Complex(100, 100))).ifPresent(Console::writeLine);  
    }  
}
```

`Optional<T>` sınıfının `filter` metodu, optional dolu ve parametresi aldığı koşulu (predicate) sağlıyorsa dolu, sağlamıyorsa boş optional nesnesine geri döner.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Optional;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var factory = new RandomComplexFactory(new Random());  
        var lengthThreshold = Console.readUInt("Input threshold:");  
        var optZ = Optional.of(factory.createRandom(-10, 11)).filter(z -> z.getLength() > lengthThreshold);  
  
        optZ.ifPresentOrElse(Console::writeLine, () -> Console.writeLine("Complex not generated"));  
    }  
}
```

Optional sınıflarının `map` metotları ile bir optional'dan **başka** bir optional elde edilebilir. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Optional;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var factory = new RandomComplexFactory(new Random());  
        var lengthThreshold = Console.readUInt("Input threshold:");  
        Optional.of(factory.createRandom(-10, 11))  
                .filter(z -> z.getLength() > lengthThreshold)  
                .map(Complex::toString)  
                .ifPresentOrElse(s -> Console.writeLine("z = %s", s), () -> Console.writeLine("Complex not generated"));  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Optional;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var factory = new RandomComplexFactory(new Random());  
        var lengthThreshold = Console.readUInt("Input threshold:");  
        Optional.of(factory.createRandom(-10, 11))  
                .filter(z -> z.getLength() > lengthThreshold)  
                .map(Complex::getLength)  
                .ifPresentOrElse(s -> Console.writeLine("norm = %s", s), () -> Console.writeLine("Complex not generated"));  
    }  
}
```

  `Optional<T>` sınıfının `ofNullable` metodu parametresi ile null referans alırsa boş optional, null dışı bir referans alırsa referans ile birlikte dolu optional'a geri döner.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Optional;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var factory = new RandomComplexFactory(new Random());  
        var lengthThreshold = Console.readUInt("Input threshold:");  
  
        var z = factory.createRandom(-10, 11);  
  
        Optional.ofNullable(z.getLength() > lengthThreshold ? z : null)  
                .map(Complex::toString)  
                .ifPresentOrElse(s -> Console.writeLine("z = %s", s), () -> Console.writeLine("Complex not generated"));  
    }  
}
```

Yukarıdaki demo örneklerde kullanılan sınıflar:

```java
package org.csystem.math;  
  
import lombok.AllArgsConstructor;  
import lombok.Getter;  
import lombok.experimental.Accessors;  
  
import static java.lang.Math.sqrt;  
  
@AllArgsConstructor  
@Accessors(prefix = "m_")  
@Getter  
public class Complex {  
    private static final double DELTA = 0.00001;  
    private final double m_real;  
    private final double m_imag;  
      
    private static Complex add(double re1, double im1, double re2, double im2)  
    {  
       return new Complex(re1 + re2, im1 + im2);  
    }  
      
    private static Complex subtract(double re1, double im1, double re2, double im2)  
    {  
       return add(re1, im1, -re2, -im2);       
    }  
      
    public Complex()  
    {  
       m_real = m_imag = 0;  
    }  
      
    public Complex(double real)  
    {  
       m_real = real;  
       m_imag = 0;  
    }  
  
    public static Complex add(double val, Complex z)  
    {  
       return add(val, 0, z.m_real, z.m_imag);  
    }  
      
    public Complex add(Complex other)  
    {  
       return add(m_real, m_imag, other.m_real, other.m_imag);  
    }  
      
    public Complex add(double val)  
    {  
       return add(m_real, m_imag, val, 0);  
    }    
      
    public static Complex subtract(double val, Complex z)  
    {  
       return subtract(val, 0, z.m_real, z.m_imag);  
    }  
      
    public Complex subtract(Complex other)  
    {  
       return subtract(m_real, m_imag, other.m_real, other.m_imag);  
    }  
      
    public Complex subtract(double val)  
    {  
       return subtract(m_real, m_imag, val, 0);  
    }  
  
    public Complex getConjugate()  
    {             
       return new Complex(m_real, -m_imag);  
    }  
      
    public double getNorm()  
    {  
       return sqrt(m_real * m_real + m_imag * m_imag);  
    }  
      
    public double getLength()  
    {  
       return getNorm();  
    }  
  
    public boolean equals(Object other)  
    {  
       return other instanceof Complex z && Math.abs(m_real - z.m_real) < DELTA && Math.abs(m_imag - z.m_imag) < DELTA;  
    }  
  
    public String toString()  
    {  
       return "(%.2f, %.2f)".formatted(m_real, m_imag);  
    }  
}
```


```java
package org.csystem.math.util;  
  
import org.csystem.math.Complex;  
  
import java.util.Optional;  
import java.util.function.Predicate;  
  
public final class ComplexUtil {  
    private ComplexUtil()  
    {  
        throw new UnsupportedOperationException("Utility class");  
    }  
  
    public static Optional<Complex> findFirst(Complex [] zs, Predicate<Complex> predicate)  
    {  
        for (var z : zs)  
            if (predicate.test(z))  
                return Optional.of(z);  
  
        return Optional.empty();  
    }  
  
  
}
```

```java
package org.csystem.math.util;  
  
import org.csystem.math.Complex;  
  
import java.util.function.Predicate;  
import java.util.random.RandomGenerator;  
  
public class RandomComplexFactory {  
    private final RandomGenerator m_randomGenerator;  
  
    public RandomComplexFactory(RandomGenerator randomGenerator)  
    {  
        m_randomGenerator = randomGenerator;  
    }  
  
    public Complex createRandom(double origin, double bound)  
    {  
        return new Complex(m_randomGenerator.nextDouble(origin, bound), m_randomGenerator.nextDouble(origin, bound));  
    }  
  
    public Complex [] createRandom(int count, double origin, double bound)  
    {  
        var result = new Complex[count];  
  
        for (var i = 0; i < count; i++)  
            result[i] = createRandom(origin, bound);  
  
        return result;  
    }  
}
```

Aşağıdaki, ikinci dereceden denklemin köklerini hesaplayan metodu ve test kodlarını inceleyiniz

```java
package org.csystem.math.util.equation;  
  
import java.util.Optional;  
  
public final class EquationUtil {  
    private EquationUtil()  
    {  
        throw new UnsupportedOperationException("Utility class");  
    }  
  
    public static Optional<QuadraticEquationRoots> solveQuadraticEquation(double a, double b, double c)  
    {  
        var disc = b * b - 4 * a * c;  
  
        if (disc >= 0) {  
            var sqrt = Math.sqrt(disc);  
  
            return Optional.of(new QuadraticEquationRoots((-b + sqrt) / (2 * a), (-b - sqrt) / (2 * a)));  
        }  
  
        return Optional.empty();  
    }  
    
    //...
}
```

```java
package org.csystem.math.util.equation;  
  
import lombok.AllArgsConstructor;  
import lombok.ToString;  
  
@AllArgsConstructor  
@ToString  
public class QuadraticEquationRoots {  
    private static final double VALUE = 0.000001;  
    public final double x1;  
    public final double x2;  
  
    //...
   
    @Override  
    public boolean equals(Object other)  
    {  
        return other instanceof QuadraticEquationRoots r  
                && Math.abs(x1 - r.x1) < VALUE  
                && Math.abs(x2 - r.x2) < VALUE;  
    }  
}
```


Test kodları

```java
package org.csystem.util.equation;  
  
import org.csystem.math.util.equation.EquationUtil;  
import org.csystem.math.util.equation.QuadraticEquationRoots;  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
public class EquationUtilQuadraticEquationTests {  
    @Test  
    public void givenValues_whenCoefficients_thenReturnDifferentRoots()  
    {  
        var a = 1;  
        var b = -3;  
        var c = -18;  
        var expected = new QuadraticEquationRoots(6, -3);  
        var actualOpt = EquationUtil.solveQuadraticEquation(a, b, c);  
  
        Assertions.assertTrue(actualOpt.isPresent());  
        Assertions.assertEquals(expected, actualOpt.get());  
    }  
  
    @Test  
    public void givenValues_whenCoefficients_thenReturnSameRoots()  
    {  
        var a = 1;  
        var b = 4;  
        var c = 4;  
        var expected = new QuadraticEquationRoots(-2, -2);  
        var actualOpt = EquationUtil.solveQuadraticEquation(a, b, c);  
  
        Assertions.assertTrue(actualOpt.isPresent());  
        Assertions.assertEquals(expected, actualOpt.get());  
    }  
  
    @Test  
    public void givenValues_whenCoefficients_thenNoRealRoots()  
    {  
        var a = 1;  
        var b = 1;  
        var c = 1;  
        var actualOpt = EquationUtil.solveQuadraticEquation(a, b, c);  
  
        Assertions.assertTrue(actualOpt.isEmpty());  
    }  
}
```

Bir sınıfın bir veri elemanı da optional bir sınıf türünden olabilir. Pratikte çok karşımıza çıkmasa da bazı durumlarda anlamlı olabilmektedir. 

Aşağıdaki demo sınıfı inceleyiniz

```java
class Student {  
    private String m_firstName;  
    private Optional<String> m_middleName;  
    private String m_familyName;  
    private Optional<LocalDate> m_graduationDate;  
  
    //...  
  
    public Student(String firstName, String familyName)  
    {  
        this(firstName, null, familyName, null);  
    }  
  
    public Student(String firstName, String middleName, String familyName)  
    {  
        this(firstName, middleName, familyName, null);  
    }  
  
    public Student(String firstName, String familyName, LocalDate graduationDate)  
    {  
        this(firstName, null, familyName, graduationDate);  
    }  
  
    public Student(String firstName, String middleName, String familyName, LocalDate graduationDate)  
    {  
        m_firstName = firstName;  
        m_middleName = Optional.ofNullable(middleName);  
        m_familyName = familyName;  
        m_graduationDate = Optional.ofNullable(graduationDate);  
    }  
  
    public String getFirstName()  
    {  
        return m_firstName;  
    }  
  
    public Optional<String> getMiddleName()  
    {  
        return m_middleName;  
    }  
  
    public String getFamilyName()  
    {  
        return m_familyName;  
    }  
  
    public Optional<LocalDate> getGraduationDate()  
    {  
        return m_graduationDate;  
    }  
  
    public void setFirstName(String firstName)  
    {  
        m_firstName = firstName;  
    }  
  
    public void setFamilyName(String familyName)  
    {  
        m_familyName = familyName;  
    }  
  
    public void setMiddleName(String middleName)  
    {  
        m_middleName = Optional.ofNullable(middleName);  
    }  
  
    public void setGraduationDate(LocalDate graduationDate)  
    {  
        m_graduationDate = Optional.ofNullable(graduationDate);  
    }  
  
    //...  
}
```

**Anahtar Notlar:** Sınıf veri elemanının optional sınıf türünden olması durumunda bazı static kod analizi araçları uyarı verebilmektedir. Programcının ya bu uyarı ile devam etmesi ya da static kod analizi aracının konfigürasyonunda uyarıyı kaldırması gerekir. Şüphesiz uyarı ciddiye alınmalıdır ve emin olunduktan sonra devam edilmelidir.

Optional bir sınıf türden değişken metot parametre değişkeni olarak kullanılabilse de pratikte çok çok kullanışlı değildir. Bu tarz bir durum çoğu zaman başka tekniklerle de daha okunabilir/algılanabilir olarak çözülebilir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.geometry.Point;  
  
import java.time.LocalDate;  
import java.util.Optional;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var p1 = Point.createCartesian(100, 100);  
        var p2 = Point.createCartesian(200, 300);  
          
        Util.write(p1, Optional.of(LocalDate.now()));  
        Util.write(p2, Optional.empty());  
    }  
}  
  
class Util {  
    public static void write(Point p, Optional<LocalDate> dateOpt)  
    {  
        if (dateOpt.isPresent())  
            Console.writeLine("Point:%s, Date:%s", p, dateOpt.get());  
        else  
            Console.writeLine("Point:%s", p);
    }  
}
```

Aşağıdaki write metodu overload edilerek de aynı işlem yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.geometry.Point;  
  
import java.time.LocalDate;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var p1 = Point.createCartesian(100, 100);  
        var p2 = Point.createCartesian(200, 300);  
  
        Util.write(p1, LocalDate.now());  
        Util.write(p2);  
    }  
}  
  
class Util {  
    public static void write(Point p, LocalDate localDate)  
    {  
        Console.writeLine("Point:%s, Date:%s", p, localDate);  
        //...  
    }  
  
    public static void write(Point p)  
    {  
        Console.writeLine("Point:%s", p);  
        //...  
    }  
}
```

##### Invariance Covariance ve ContraVariance Kavramları

Bunlar generic türler ve inheritance ilişkisinin kullanımını içeren ileri düzey kavramlardır. A ve B sınıfları arasında aşağıdaki gibi bir türetme ilişkisi olsun.

![variance-inheritance](./media/variance-inheritance.png)

ve aşağıdaki gibi bir generic UDT olsun

![variance-generic-class](./media/variance-generic-class.png)

Java'da default olarak `X<B>` türünden bir referans `X<A>` türünden bir referansa doğrudan (implicit) atanamaz. Buradaki implicit conversion'ın yapılamamasına `invariance` denilmektedir. Bu durumda Java, UDT'ler açısından default olarak invariant'dır.  Örneğin:

```java
ArrayList<Integer> integers = new ArrayList<>();  
  
//...  
  
ArrayList<Number> number = integers; //error
```

`X<B>` türünden bir referansın `X<? extends A>` türünden bir referansa doğrudan (implicit) atanabilmesine `covariance` denir. Bu durumda `covariant` yapılabilmesi `? extends <taban tür>` sentaksı ile açılım yapılarak gerçekleştirilir. Örneğin.

```java
ArrayList<Integer> integers = new ArrayList<>();  
  
//...  
  
ArrayList<? extends Number> numbers = integers;
```

Burada aslında bir üst sınır (upper bound) verilmiştir. Bu durumda numbers ile doğrudan add gibi collection'a ekleme yapan metotlar çağrılamaz, get gibi geri dönüş değeri generic parametre türünden olan bir metot çağrılabilir. Çünkü burada add'in açılıma ilişkin parametresi doğrudan bir türü belirtmez. Yukarıdaki durumu daha genelleştirmek amaçlı aşağıdaki demo örneği inceleyiniz.

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.ArrayList;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        X<B> xb = new X<>();  
        X<? extends A> xa = xb;  
  
        xb.foo(new B());  
        xa.foo(new A());  //error
    }  
}  
  
  
class A {  
    //  
}  
  
class B extends A {  
    //...  
}  
class X<T> {  
    public void foo(T t)  
    {  
        //...  
    }  
}
```

Buna göre aslında bu durum `read only` ya da `read safety` bir kullanımdır. 

`X<A>` türünden bir referansın `X<? super B>` türünden bir referansa doğrudan (implicit) atanabilmesine `contravariance` denir. Bu durumda `contravariant` yapılabilmesi `? super <tür>` sentaksı ile açılım yapılarak gerçekleştirilir. Örneğin

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.ArrayList;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        ArrayList<Number> numbers = new ArrayList<>();  
  
        //...  
  
        ArrayList<? super Integer> integers = numbers;  
    }  
}
```

Burada aslında bir alt sınır (lower bound) verilmiştir. Bu durumda integers ile add gibi bir metot çağrılabilir. Yukarıdaki durumu daha genelleştirmek amaçlı aşağıdaki demo örneği inceleyiniz.

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.ArrayList;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        X<A> xa = new X<>();  
        X<? super B> xb = xa;  
  
        xb.foo(new B());  
    }  
}  
  
  
class A {  
    //  
}  
  
class B extends A {  
    //...  
}  
class X<T> {  
    public void foo(T t)  
    {  
        //...  
    }
}
```

Buna göre aslında bu durum `writable` ya da `writable friendly` bir kullanımdır. 

Yukarıdaki kurallara göre `covariance` bir `producer (produce data)`, `contravariance ` ise bir `consumer (consume data)` olarak düşünülebilir. Pratikte bu kavrama `Get/Put principle` da denir. Ayrıca pek çok kaynakta bu kavram için `PECS (Producer Extends Consumer Super`) terimi de kullanılmaktadır.  

Aşağıdaki metodu  ve test kodlarını inceleyiniz

```java
package org.csystem.util.numeric;

public final class NumberUtil {
	//...
	public static void copy(List<? extends Number> src, List<? super Number> dest)  
	{  
	    for (var n : src)  
	       dest.add(n);  
	}
}
```

```java
package org.csystem.util.numeric;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.util.ArrayList;  
import java.util.List;  
  
public class NumberUtilCopyTest {  
    @Test  
    void givenTwoLists_whenIntegerAnNumberInstantiate_thenCopy()  
    {  
        List<Integer> src = new ArrayList<>();  
  
        src.add(10);  
        src.add(20);  
        src.add(30);  
  
        List<Number> dest = new ArrayList<>();  
        List<Number> expected = new ArrayList<>();  
  
        expected.add(10);  
        expected.add(20);  
        expected.add(30);  
  
        NumberUtil.copy(src, dest);  
  
        Assertions.assertEquals(src.size(), dest.size());  
        Assertions.assertEquals(expected, dest);  
    }  
  
    @Test  
    void givenTwoLists_whenIntegerAndObjectInstantiate_thenCopy()  
    {  
        List<Integer> src = new ArrayList<>();  
  
        src.add(10);  
        src.add(20);  
        src.add(30);  
  
        List<Object> dest = new ArrayList<>();  
        List<Object> expected = new ArrayList<>();  
  
        expected.add(10);  
        expected.add(20);  
        expected.add(30);  
  
        NumberUtil.copy(src, dest);  
  
        Assertions.assertEquals(src.size(), dest.size());  
        Assertions.assertEquals(expected, dest);  
    }  
}
```

Java'da variance kavramının bu şekilde kullanımına `use-site variance` da denilmektedir. Bazı programlama dillerinde (örneğin Kotlin) covariance veya contravariance tür tanımlamasında belirlenebilmektedir. Buna da  `declaration site variance` denilmektedir. Java'da `declaration site variance` yoktur.

Java'da referans dizileri covariance özelliktedir. 

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        String [] str = {"ankara", "istanbul", "izmir"};  
        Object [] objs = str;  
  
        for (var s : objs)  
            System.out.println(s);  
    }  
}
```

Aşağıdaki örneği ve hataları inceleyiniz

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        int [] a = {1, 2, 3, 4};  
          
        Number [] b = a; //error  
        Number [] c = (Number[]) a; //error  
    }  
}
```
##### Comparable Arayüzü

Bu arayüz mantıksal olarak iki nesnesi sıraya sokulabilen (ordering) sınıflar tarafından bir convention olarak implemente edilir. Sıraya sokma işlemi yapan pek çok metot bu arayüzü destekleyen sınıflar türünden nesnelerin referanslarını alır ve arayüzün `compareTo` metodunu çağırarak karşılaştırmayı yapar. Bu karşılaştırmaya Java'da `natural comaprison` da denilmektedir. Bu durumda mantıksal olarak sıraya sokulabilecek kavramlara ilişkin sınıfların bu arayüzü desteklemesi tavsiye edilir. Bu arayüzü destekleyen sınıflara şunlar örnek olarak verilebilir: Sarmalayan sınıflar, String sınıfı, enum sınıfları vb.

Aşağıdaki Fraction sınıfını inceleyiniz

```java
package org.csystem.math;  
  
public class Fraction implements Comparable<Fraction>{  
    private int m_a;  
    private int m_b;  
  
    private static Fraction add(int a1, int b1, int a2, int b2)  
    {  
        return new Fraction(a1 * b2 + a2 * b1, b1 * b2);  
    }  
  
    private static Fraction subtract(int a1, int b1, int a2, int b2)  
    {  
        return add(a1, b1, -a2, b2);  
    }  
  
    private static Fraction multiply(int a1, int b1, int a2, int b2)  
    {  
        return new Fraction(a1 * a2, b1 * b2);  
    }  
  
    private static Fraction divide(int a1, int b1, int a2, int b2)  
    {  
        return multiply(a1, b1, b2, a2);  
    }  
  
    private static void check(int a, int b)  
    {  
        if (b == 0)  
            throw new IllegalArgumentException(a == 0 ? "Indeterminate" : "Undefined");  
    }  
  
    private void setSign()  
    {  
        if (m_b < 0) {  
            m_a = -m_a;  
            m_b = -m_b;  
        }  
    }  
  
    private void simplify()  
    {  
        int min = Math.min(Math.abs(m_a), m_b);  
  
        for (int i = min; i >= 2; --i)  
            if (m_a % i == 0 && m_b % i == 0) {  
                m_a /= i;  
                m_b /= i;  
                break;  
            }  
    }  
  
    private void setFields(int a, int b)  
    {  
        m_a = a;  
        m_b = b;  
    }  
  
    private void set(int a, int b)  
    {  
        if (a == 0) {  
            setFields(0, 1);  
            return;  
        }  
  
        setFields(a, b);  
        setSign();  
        simplify();  
    }  
  
    public Fraction()  
    {  
        this(0);  
    }  
  
    public Fraction(int a)  
    {  
        m_a = a;  
        m_b = 1;  
    }  
  
    public Fraction(int a, int b)  
    {  
        check(a, b);  
        set(a, b);  
    }  
  
    public int getNumerator()  
    {  
        return m_a;  
    }  
  
    public void setNumerator(int val)  
    {  
        set(val, m_b);  
    }  
  
    public int getDenominator()  
    {  
        return m_b;  
    }  
  
    public void setDenominator(int val)  
    {  
        check(m_a, val);  
        set(m_a, val);  
    }  
  
    public double getRealValue()  
    {  
        return (double) m_a / m_b;  
    }  
  
    public Fraction add(Fraction other)  
    {  
        return add(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction add(int val)  
    {  
        return add(m_a, m_b, val, 1);  
    }  
  
    public Fraction subtract(Fraction other)  
    {  
        return subtract(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction subtract(int val)  
    {  
        return subtract(m_a, m_b, val, 1);  
    }  
  
    public Fraction multiply(Fraction other)  
    {  
        return multiply(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction multiply(int val)  
    {  
        return multiply(m_a, m_b, val, 1);  
    }  
  
    public Fraction divide(Fraction other)  
    {  
        return divide(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction divide(int val)  
    {  
        return divide(m_a, m_b, val, 1);  
    }  
  
    public void inc()  
    {  
        m_a += m_b;  
    }  
  
    public void dec()  
    {  
        m_a -= m_b;  
    }  
  
    @Override  
    public int compareTo(Fraction other)  
    {  
        return m_a * other.m_b - other.m_a * m_b;  
    }  
  
    @Override  
    public boolean equals(Object other)  
    {  
        return other instanceof Fraction f && compareTo(f) == 0;  
    }  
  
    @Override  
    public String toString()  
    {  
         return "%d%s".formatted(m_a, m_b != 1 ? " / %d = %.6f".formatted(m_b, getRealValue()) : "");  
    }  
}
```

Comparable arayüzünün desteklenmediği ancak sıralamanın gerektiği durumlarda genel olarak fonksiyonel bir arayüz olan `Comparator` arayüzü kullanılır. Buna göre örneğin Comparator parametreli bir metot karşılaştırma kriterini bir callable olarak almış olur.
##### Objects sınıfı

JavaSE'ye Java 7 ile birlikte `Objects` isimli utility bir sınıf eklenmiştir. Bu sınıfın temel amacı bir takım kontrollerin kolay bir biçimde yapılabilmesini sağlamaktır. Bu sınıf eklendikten sonra var olan diğer sınıfların hemen hepsi ilgili kontrolleri yaparken bu sınıfı kullanmakta ve dokümantasyonda da bu sınıfın ilgili metodunu çağrıldığını söylemektedir. Java programcısının ilgili kontrollerde bu sınıfı kullanması tavsiye edilir.

Sınıfın `equals` metodu iki tane object'in mantıksal eşitlik karşılaştırmasını yapar. Bu metodun aldığı argümanların her ikisi de null ise true değerine geri döner, birinci argüman null dışı ise, birinci parametreye ilişkin referans ile equals metodunu çağırır ve geri dönüş değerine geri döner. Bunlar dışında false değerine geri döner.

Aşağıdaki metodu ve test kodlarını inceleyiniz

```java

public class CSDArrayList<E> {
	//...
	@Override  
	public boolean equals(Object other)  
	{  
	    if (other == this)  
	        return true;  
	  
	    if (!(other instanceof CSDArrayList<?> otherList))  
	        return false;  
	  
	    if (otherList.size() != m_index)  
	        return false;  
	  
	    for (var  i = 0; i < m_index; ++i)  
	        if (!Objects.equals(m_elements[i], otherList.m_elements[i]))  
	            return false;  
	  
	    return true;  
	}
	//...
}
```

```java
package org.csystem.collection;  
  
import org.junit.jupiter.api.Test;  
  
import static org.junit.jupiter.api.Assertions.assertEquals;  
import static org.junit.jupiter.api.Assertions.assertNotEquals;  
  
public class CSDArrayListEqualsTest {  
    @Test  
    void givenValues_whenLists_thenEquals()  
    {  
        var list1 = new CSDArrayList<String>();  
        var list2 = new CSDArrayList<String>();  
  
        list1.add("1");  
        list1.add("2");  
        list1.add("3");  
  
        list2.add("1");  
        list2.add("2");  
        list2.add("3");  
  
        assertEquals(list1, list2);  
    }  
  
    @Test  
    void givenValues_whenLists_thenLengthNotEqual()  
    {  
        var list1 = new CSDArrayList<String>();  
        var list2 = new CSDArrayList<String>();  
  
        list1.add("1");  
        list1.add("2");  
        list1.add("3");  
  
        list2.add("1");  
        list2.add("2");  
  
        assertNotEquals(list1, list2);  
    }  
  
    @Test  
    void givenValues_whenLists_thenDataNotEqual()  
    {  
        var list1 = new CSDArrayList<String>();  
        var list2 = new CSDArrayList<String>();  
  
        list1.add("1");  
        list1.add("2");  
        list1.add("3");  
  
        list2.add("1");  
        list2.add("2");  
        list2.add("4");  
  
        assertNotEquals(list1, list2);  
    }  
  
    @Test  
    void givenValues_whenSameLists_thenEquals()  
    {  
        var list1 = new CSDArrayList<String>();  
  
        list1.add("1");  
        list1.add("2");  
        list1.add("3");  
  
        assertEquals(list1, list1);  
    }  
  
  
    @Test  
    void givenValues_whenListAndOtherTypedObject_thenNotEqual()  
    {  
        var list1 = new CSDArrayList<String>();  
  
        list1.add("1");  
        var s = "1";  
  
        assertNotEquals(list1, s);  
    }  
}
```

Bu sınıfın `compare` metodu aldığı `Comparator<T>` fonksiyonel arayüzü ile birinci ve ikinci parametresi ile aldığı referansları mantıksal karşılaştırır. Duruma göre klasik comparison değerlerinden birine geri döner. 

Aşağıdaki metotları ve test kodlarını inceleyiniz

```java
public final class ArrayUtil {
	//...
	public static <T extends Comparable<? super T>> void bubbleSort(T[] a)  
	{  
	    for (var i = 0; i < a.length - 1; ++i)  
	        for (var k = 0; k < a.length - 1 - i; ++k)  
	            if (a[k + 1].compareTo(a[k]) < 0)  
	                swap(a, k, k + 1);  
	}  
	  
	public static <T> void bubbleSort(T[] a, Comparator<? super T> comparator)  
	{  
	    for (var i = 0; i < a.length - 1; ++i)  
	        for (var k = 0; k < a.length - 1 - i; ++k)  
	            if (Objects.compare(a[k + 1], a[k], comparator) < 0)  
	                swap(a, k, k + 1);  
	}
	//...
}
```

```java
package org.csystem.util.array;  
  
import org.junit.jupiter.api.Test;  
  
import java.math.BigDecimal;  
  
import static org.junit.jupiter.api.Assertions.assertArrayEquals;  
  
public class ArrayUtilGenericBubbleSortTest {  
    @Test  
    void givenValue_whenBigDecimalArray_thenReturnsSortedAscending()  
    {  
        BigDecimal[] a = {BigDecimal.valueOf(1), BigDecimal.valueOf(0), BigDecimal.valueOf(3),  
                BigDecimal.valueOf(5), BigDecimal.valueOf(-4), BigDecimal.valueOf(10)};  
        BigDecimal[] expected = {BigDecimal.valueOf(-4), BigDecimal.valueOf(0), BigDecimal.valueOf(1),  
                BigDecimal.valueOf(3), BigDecimal.valueOf(5), BigDecimal.valueOf(10)};  
  
        ArrayUtil.bubbleSort(a);  
  
        assertArrayEquals(expected, a);  
    }  
  
    @Test  
    void givenValue_whenBigDecimalArray_thenReturnsSortedDescending()  
    {  
        BigDecimal[] a = {BigDecimal.valueOf(1), BigDecimal.valueOf(0), BigDecimal.valueOf(3),  
                BigDecimal.valueOf(5), BigDecimal.valueOf(-4), BigDecimal.valueOf(10)};  
        BigDecimal[] expected = {BigDecimal.valueOf(10), BigDecimal.valueOf(5), BigDecimal.valueOf(3),  
                BigDecimal.valueOf(1), BigDecimal.valueOf(0), BigDecimal.valueOf(-4)};  
  
  
        ArrayUtil.bubbleSort(a, (b1, b2) -> b2.compareTo(b1));  
  
        assertArrayEquals(expected, a);  
    }  
}
```

Sınıfın `isNull` ve `nonNull`metotları  parametreleri ile aldıkları referansların null olup olmadığını test ederler. Bu metotlar özellikle `Predicate` arayüzlere method reference olarak verilebilmesi için bulundurulmuştur. Programcı da kontrollerinde kullanabilir.

Sınıfın `requireNonNull` metotları parametreleri ile aldığı referansların null olması durumunda`NullPointerException` fırlatırlar, null değilse referansa geri dönerler. Metodun String parametreli overload'u `NullPointerException` fırlatılması durumunda geçilecek mesajı alır. Metodun `Supplier<String>` parametreli overload'u exception mesajına ilişkin bir supplier callback almaktadır. Bu metot Java 8 ile eklenmiştir. 

Aşağıdaki metodu inceleyiniz

```java
public class ArrayUtil {
	public static void drawHistogram(int [] data, int n, char ch)  
	{  
	    Objects.requireNonNull(data, "data can not be null");  
	    var maxValue = ArrayUtil.max(data);  
	  
	    for (var grade : data) {  
	        var count = (int)Math.floor(grade * n / (double)maxValue);  
	  
	        while (count-- > 0)  
	            System.out.print(ch);  
	  
	        System.out.println();  
	    }  
	}
}
```


Sınıfın `requireNonNullElse` metodu aldığı referans null ise ikinci parametresi ile aldığı referansa geri dönmektedir. Bu metot Java 9 ile eklenmiştir.

Aşağıdaki metodu inceleyiniz

```java
public class ArrayUtil {
	//...
	public static int [] randomArray(RandomGenerator randomGenerator, int count, int origin, int bound)  
	{  
	    randomGenerator = Objects.requireNonNullElse(randomGenerator, new Random());  
	  
	    var a = new int[count];  
	  
	    for (var i = 0; i < count; ++i)  
	        a[i] = randomGenerator.nextInt(origin, bound);  
	  
	    return a;  
	}
	
	//...
}
```

Sınıfın `requireNonNullElseGet` metodu aldığı referans ile null ise ikinci parametresi ile aldığı aldığı `Supplier<? extends T>` ile elde ettiği referansa geri döner. Bu metot Java 9 ile eklenmiştir.

Aşağıdaki metodu inceleyiniz

```java
public class StringUtil {
	//...
	public static String randomText(RandomGenerator randomGenerator, int count, CharSequence charSequence)  
	{  
	    randomGenerator = Objects.requireNonNullElseGet(randomGenerator, Random::new);  
	    char [] c = new char[count];  
	  
	    for (int i = 0; i < count; ++i)  
	       c[i] = charSequence.charAt(randomGenerator.nextInt(charSequence.length()));  
	  
	    return String.valueOf(c);  
	}
	
	//...
}
```


Sınıfın diğer metotları örnekler içerisinde kullanılarak ele alınacaktır.
##### SuppressWarnings Annotation

Bu annotation bazı warning durumlarını kaldırmak amaçlı kullanılır. SuppressWarnings ile her warning kaldırılamaz. Java Language Specification'a (JLS) göre SuppressWarnings ile aşağıdaki warning'ler kaldırılabilir:

**unchecked:** Yapılan işlemin kontrol edilmesi gerektiği ancak programcının kontrol etmediğinde verilen warning mesajını kaldırmak için kullanılır. Programcı kontrol işleminin gerekmediğine emin olduğunda uyarıyı kaldırabilir.

Aşağıdaki demo örnekteki tehlikeli durumu inceleyiniz. B sınıfında aynı tehlikenin olmadığına dikkat ediniz. Her ne kadar A sınıfı için de uyarı kaldırılabilse de tavsiye edilmez.

```java
package org.csystem.app;  
  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        Object [] objects = {"ankara", 10, 2.3, new Random()};  
  
        A<String> a = new A<>(objects);  
  
        for (int i = 0; i < a.size(); ++i)  
            log.info("a[{}] = {}", i, a.get(i).toUpperCase());  
    }  
}  
  
class A<T> {  
    private final T [] m_t;  
    private int m_index;  
  
    public A(Object [] objects)  
    {  
        m_t = (T []) objects;  
    }  
  
    public int size()  
    {  
        return m_t.length;  
    }  
  
    public boolean add(T t)  
    {  
        if (m_index == m_t.length)  
            return false;  
  
        m_t[m_index++] = t;  
  
        return true;  
    }  
  
    public T get(int index)  
    {  
        //...  
        return m_t[index];  
    }  
}  
  
  
class B<T> {  
    private final T [] m_t;  
    private int m_index;  
  
    @SuppressWarnings("unchecked")  
    public B(int size)  
    {  
        m_t = (T []) new Object[size];  
    }  
  
    public int size()  
    {  
        return m_t.length;  
    }  
  
    public boolean add(T t)  
    {  
        if (m_index == m_t.length)  
            return false;  
  
        m_t[m_index++] = t;  
  
        return true;  
    }  
  
    public T get(int index)  
    {  
        //...  
        return m_t[index];  
    }  
}
```

**deprecation:** Deprecated olan bir warning'i kaldırmak için kullanılabilir.

**removal:** İleride silinecek olan bir sentaktik elemanın kullanımında verilen warning'in kaldırılması için kullanılır. Tipik olarak `Deprecated` annotation'ının `forRemoval` attribute'unun true olması durumunda verilen uyarının kaldırılması için kullanılır.

**preview:** Dile ya da bir kütüphaneye eklenmiş olan bir özelliğin veya ilgili kütüphane elemanının (class, package, method vs.) henüz daha `preview` aşamasında olması durumunda verilen warning'in kaldırılması için kullanılır.

Bu warning'ler `String []` türden value attribute'u ile verilebilir. JLS bu durumu esnek bırakmıştır. Yani buradaki warning'lerin kaldırılabilir olması zorunludur ancak ek olarak başka warning'ler de eklenmiş olabilir. Her ne şekilde olursa programcı bu warning'leri kaldırırken kesinlikle emin olmalıdır. Bu durum tamamen programcının sorumluluğudur. Yani bu annotation dikkatli kullanılmalıdır.

##### JavaSE Collections

Java'da veri yapılarına ilişkin türlere (user defined type) **collections** denir. Bu bölümde JavaSE'de bulunan ve pratikte çok kullanılan collection'lar ele alınacaktır. Geri kalan collection'lar `Java ile Uygulama Geliştirme II` kursunda ele alınacaktır.

###### Iterator Kalıbı

Bir veri yapısına ait elemanların, veri yapısı içerisinde nasıl tutulduğundan ve veri yapısının algoritmasından bağımsız olarak dolaşılabilmesi (iteration) için kullanılan tasarım kalıbına **iterator pattern** denir. Yani aslında veriler bir iterator yardımıyla tutulur. Iterator ile her adımda mantıksal ilgili elemana erişilir. Böylelikle programcı verilerin nasıl tutulduğundan bağımsız dolaşılan kodlar yazabilir. Java'da iterator kalıbının implementasyonu için `Iterable` ve `Iterator` arayüzleri kullanılır. 

###### Iterable ve Iterator Arayüzleri

Bu arayüzler generic'dir. Iterable arayüzünün Iterator referansına geri dönen bir `iterator` isimli bir metodu bulunur. Iterator arayüzünün ise Java 8'den itibaren `hasNext` ve `next` isimli iki tane absract metodu bulunmaktadır. Java 8'den önce `remove` isimli metot da abstract olarak bulunmaktaydı, Java 8 ile birlikte remove metodu default metot olarak bulunur ve default olarak yalnızca `UnsupportedOperationException` fırlatır. Bu arayüzün Java 8 ile eklenen `forEachRemaning` isimli default bir metodu vardır. Bu metot ileride ele alınacaktır. Iterable arayüzünün de yine Java 8 ile birlikte eklenen `forEach` ve `spliterator` isimli default metotları da bulunur. Bu metotlar da yine ileride ele alınacaktır.

Iterator arayüzünün `hasNext` metodu elemanın var olup olmadığına ilişkin (tipik olarak bir sonraki eleman var mı?) boolean türden bir değere geri döner. `next` metodu ile ilgili eleman elde edilerek (tipik olarak bir sonraki eleman) iterator **mantıksal olarak** ilerletilir. next metodu eleman yoksa `NoSuchElement` exception fırlatır. Bu durumda bir `Iterator` referansı ile veri yapısının dolaşımı tipik olarak şu şekilde yapılabilir:

```java
ArrayList<String> texts = new ArrayList<>();

//...

Iterator<String> iter = texts.iterator();

while (iter.hasNext()) {
	String s = iter.next();
	
	//...
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.ArrayList;  
import java.util.Iterator;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var texts = new ArrayList<String>();  
  
        while (true) {  
            var s = Console.read("Input text:");  
  
            if ("quit".equals(s))  
                break;  
  
            texts.add(s);  
        }  
  
        Iterator<String> iter = texts.iterator();  
  
        while (iter.hasNext()) {  
            String s = iter.next();  
  
            log.info(s);  
        }  
    }  
}
```

for-each döngüsünün : den sonraki kısmına ilişkin referansın `Iterable`arayüzünü destekleyen bir referans türünden olması gerekir. Aksi durumda error oluşur. Iterable arayüzü de Java 5 ile eklenmiştir.  a, `Iterable<T>` arayüzünü destekleyen bir tür ise 

```java
for (T t : a)
	<deyim>
```

döngüsü için derleyici yaklaşık olarak aşağıdaki kodu üretir:

```java
{
	Iterator<T> iter = a.iterator();
	T t;
	
	while (iter.hasNext()) {
		t = iter.next();
		<deyim>
	}		
}
```

**Anahtar Notlar:** Diziler sentaks olarak for-each döngüsü ile dolaşılabilirdir ancak `Iterable` arayüzünü desteklemezler.

Aşağıdaki test kolarını ve ilgili sınıfı inceleyiniz

```java
package org.csystem.generator.random;  
  
import lombok.AllArgsConstructor;  
import lombok.experimental.Accessors;  
  
import java.util.Iterator;  
import java.util.NoSuchElementException;  
import java.util.random.RandomGenerator;  
  
@AllArgsConstructor  
@Accessors(prefix = "m_")  
public class RandomIntGenerator implements Iterable<Integer> {  
    private final RandomGenerator m_randomGenerator;  
    private final int m_count;  
    private final int m_origin;  
    private final int m_bound;  
  
    @Override  
    public Iterator<Integer> iterator()  
    {  
        return new Iterator<>() {  
            int idx;  
            @Override  
            public boolean hasNext()  
            {  
                return idx < m_count;  
            }  
  
            @Override  
            public Integer next()  
            {  
                if (!hasNext())  
                    throw new NoSuchElementException("Can not generate a value");  
  
                ++idx;  
  
                return m_randomGenerator.nextInt(m_origin, m_bound);  
            }  
        };  
    }  
}
```

```java
package org.csystem.generator.random;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.util.Random;  
  
public class RandomIntGeneratorTest {  
    private static boolean isBetween(int a, int origin, int bound)  
    {  
        return origin <= a && a < bound;  
    }  
  
    @Test  
    public void iterate_whenCIncrementCounter_thenEqualCount()  
    {  
        var count = 10;  
        var origin = 1;  
        var bound = 100;  
        var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
        int counter = 0;  
  
        for (var ignore : generator)  
            ++counter;  
  
        Assertions.assertEquals(count, counter);  
    }  
  
    @Test  
    public void iterate_whenGenerateValues_thenAllInRange()  
    {  
        var count = 10;  
        var origin = 1;  
        var bound = 100;  
        var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
  
        for (var val : generator)  
            Assertions.assertTrue(isBetween(val, origin, bound));  
    }  
}
```

Iterable arayüzünün `forEach` default metodu, default implementasyonda for-each döngüsü ile her adımda `Consumer` arayüzü ile aldığı callable'ı çağırır.

Yukarıdaki test kodları aşağıdaki gibi de yazılabilir

```java
package org.csystem.generator.random;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.util.Random;  
  
public class RandomIntGeneratorTest {  
    private int m_counter;  
    private static boolean isBetween(int a, int origin, int bound)  
    {  
        return origin <= a && a < bound;  
    }  
  
    @Test  
    public void iterate_whenCIncrementCounter_thenEqualCount()  
    {  
        var count = 10;  
        var origin = 1;  
        var bound = 100;  
        var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
  
        generator.forEach(i -> ++m_counter);  
        Assertions.assertEquals(count, m_counter);  
    }  
  
    @Test  
    public void iterate_whenGenerateValues_thenAllInRange()  
    {  
        var count = 10;  
        var origin = 1;  
        var bound = 100;  
        var generator = new RandomIntGenerator(new Random(), count, origin, bound);  
  
        generator.forEach(val -> Assertions.assertTrue(isBetween(val, origin, bound)));  
    }  
}
```

Aşağıdaki test kolarını ve ilgili sınıfı inceleyiniz. (Sınıfın adım adım implementasyonunu github'dan inceleyiniz)

```java
package org.csystem.generator.range;  
  
import lombok.AllArgsConstructor;  
import lombok.experimental.Accessors;  
  
import java.util.Iterator;  
import java.util.NoSuchElementException;  
import java.util.function.IntUnaryOperator;  
  
@AllArgsConstructor  
@Accessors(prefix = "m_")  
public class IntRange implements Iterable<Integer> {  
    private final int m_begin;  
    private final int m_end;  
    private final IntUnaryOperator m_intUnaryOperator;  
  
    public IntRange(int begin, int end)  
    {  
        this(begin, end, 1);  
    }  
  
    public IntRange(int begin, int end, int step)  
    {  
        this(begin, end, a -> a + step);  
    }  
  
    @Override  
    public Iterator<Integer> iterator()  
    {  
        return new Iterator<>() {  
            int value = m_begin;  
  
            @Override  
            public boolean hasNext()  
            {  
                return value <= m_end;  
            }  
  
            @Override  
            public Integer next()  
            {  
                if (!hasNext())  
                    throw new NoSuchElementException("Can not generate a value");  
  
                var result = value;  
                value = m_intUnaryOperator.applyAsInt(value);  
  
                return result;  
            }  
        };  
    }  
}
```

```java
package org.csystem.generator.range;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
public class IntRangeTest {  
    private int m_value;  
  
    private void step2ForEachCallback(int val, int step)  
    {  
        Assertions.assertEquals(m_value, val);  
        m_value += step;  
    }  
  
    private void operatorForEachCallback(int val)  
    {  
        Assertions.assertEquals(m_value, val);  
        m_value = 2 * m_value + 1;  
    }  
  
    @Test  
    public void givenStep_whenOne_thenGenerateValues()  
    {  
        var begin = 10;  
        var end = 20;  
        m_value = begin;  
  
        new IntRange(begin, end).forEach(val -> Assertions.assertEquals(m_value++, val));  
    }  
  
    @Test  
    public void givenStep_whenTwo_thenGenerateValues()  
    {  
        var begin = 10;  
        var end = 20;  
        var step = 2;  
        m_value = begin;  
  
        new IntRange(begin, end, step).forEach(val -> step2ForEachCallback(val, step));  
    }  
  
    @Test  
    public void givenOperator_whenTwoTimesPlusOne_thenGenerateValues()  
    {  
        var begin = 10;  
        var end = 500;  
        m_value = begin;  
  
        new IntRange(begin, end, a -> 2 * a + 1).forEach(this::operatorForEachCallback);  
    }  
}
```

Iterator arayüzünün `forEachRemaining`  default metodu, default implementasyonda `Consumer` arayüzü ile aldığı callable'ı aşağıdaki biçimde çalışarak çağırır:

```java
while (iter.hasNext())
	action.accept(iter.next());
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.ArrayList;  
import java.util.Iterator;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var texts = new ArrayList<String>();  
  
        while (true) {  
            var s = Console.read("Input text:");  
  
            if ("quit".equals(s))  
                break;  
  
            texts.add(s);  
        }  
  
        Iterator<String> iter = texts.iterator();  
  
        iter.forEachRemaining(log::info);  
    }  
}
```

###### Collection Arayüzü

`Collection<E>` arayüzü `Iterable<E>` arayüzünden türetilmiştir. Neredeyse tüm collection sınıfların Collection parametreli bir ctor'u vardır ayrıca bu arayüzün Collection parametreli `addAll` metodu da bulunmaktadır. `Collection<E>` arayüzü adeta bir collection olma anlaşmasıdır (contract). Örneğin `Collection` arayüzünü implemente eden bir sınıf `addAll` metodu ile başka bir `Collection` arayüzünü implemente eden collection sınıftaki verileri alabilir. Yani `Collection` arayüzünü implemente eden sınıflar arasında uygun açılıma göre kolay bir biçimde veri transferi yapılabilir.

Arayüzün `add` metodu ilgili collection'a ekleme yapmak için kullanılır. Bu metodun geri dönüş değeri `boolean` türdendir. `add` metodu, collection sınıfın algoritmasına göre ekleme işleminin başarı durumuna geri döner. Örneğin, `ArrayList`'in `add` metodu her zaman true dönecek şekilde override edilmiştir. Ancak örneğin, `HashSet` sınıfının add metodu aynı elemandan collection içerisinde varsa false değerine geri dönecek şekilde override edilmiştir. `HashSet` collection sınıfı ileride ele alınacaktır.

`Collection` arayüzünün `addAll` metodu `Collection<? extends E>` parametrelidir. Bu metot tipik olarak başka bir collection sınıfın elemanlarının kolaylıkla eklenmesi için kullanılır.
 
`Collection` arayüzünün `clear` metodu collection içerisinde tutulan elemanların tamamını silmek için kullanılır.
 
 `Collection` arayüzünün `contains` metodu tipik olarak bir elemanın collection içerisinde olup olmadığını test etmek için kullanılır. Bu metot null değeri aranmıyorsa equals metodunu çağırır.
  
  `Collection` arayüzünün `isEmpty` metodu collection'ın boş olup olmadığını test etmek için kullanılır.
 
 `Collection` arayüzünün `remove` metodu parametresi ile aldığı Object referansına göre bulduğu ilk elemanı siler. Yine hangi elemanı sileceğini eğer null değeri aranmıyorsa equals metoduna bakarak anlar.
 
 `Collection` arayüzünün `size` metodu ilgili collection'da tutulan eleman sayısına geri döner.
 
 `Collection` arayüzünün `toArray` metotları ile collection içerisindeki elemanlardan oluşan dizi elde edilebilir.
 
`Collection` arayüzünün diğer bazı metotları konular içerisinde ele alınacaktır.


Aşağıdaki demo örneği inceleyiniz. Örnekteki `TreeSet` sınıfı ileride detaylı olarak ele alınacaktır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.ArrayList;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var strList = new ArrayList<String>();  
        var strSet = new TreeSet<String>();  
  
        while (true) {  
            var s = Console.read("Input text:");  
  
            if ("quit".equals(s))  
                break;  
  
            strList.add(s);  
        }  
  
        Console.writeLine("String List:");  
        strList.forEach(s -> Console.write("%s ", s));  
        Console.writeLine();  
  
        strSet.addAll(strList);  
        Console.writeLine("String Set:");  
        strSet.forEach(s -> Console.write("%s ", s));  
    }  
}
```


`Collection` arayüzünden pek çok türetilmiştir. Bu arayüzlerin bazıları aslında collection sınıfları kategorize etmektedir. `Collection` arayüzünden türetilen ve collection sınıfları kategorize eden bazı önemli arayüzler ve özetle anlamları şunlardır:

`List<E>`: Aralarında öncelik-sonralık ilişkisi olan collection sınıfların arayüzüdür. Bu arayüzü implemente eden collection sınıflara liste tarzı collection sınıflar da denilmektedir. Örneğin, `ArrayList` sınıfı bu arayüzü implemente etmiştir.

`Set<E>`: Küme tarzı collection sınıfların arayüzüdür. Bu arayüzler Matematik'teki küme kavramını temsil ederler. Örneğin, eklenen elemanların her birinden birer tane olmasını ve elemanların sıralı (sorted) olarak tutulmasını sağlayan `TreeSet<E>` collection sınıfı bu arayüzü implemente etmiştir.

`Queue<E>`: Kuyruk tarzı collection sınıfların arayüzüdür. Örneğin bağlı liste veri yapısını (linked list) temsil eden `LinkedList<E>` collection sınıfı bu arayüzü de implemente eder.

`Deque<E>`: Baştan ve sondan büyüyebilen (double ended queue) collection sınıfların arayüzüdür. Örneğin baştan ve sondan dinamik olarak büyüyebilen dizi veri yapısını temsil eden `ArrayDeque<E>` collection sınıfı bu arayüzü implemente etmiştir.

Yukarıdaki arayüzler dışında `Collection` arayüzünden türetilmiş başka arayüzler de bulunmaktadır. Burada yalnızca yukarıdaki arayüzler ve onları implemente eden ve çok kullanılan sınıflar ele alınacaktır.

###### List, Queue ve Deque Arayüzleri

`List<E>` arayüzünü implemente eden sınıflardan bazıları şunlardır:

```
ArrayList<E>
Vector<E>
Stack<E>
LinkedList<E>
```

Bu arayüzde `Collection<E>` arayüzüne ek olarak listeye ilişkin metotlar vardır. Örneğin indeks parametreli `get` abstract metodu `Collection<E>` arayüzünde yoktur, bu arayüzde bulunur.

Anımsanacağı gibi `ArrayList<E>` ve `Vector<E>` dinamik büyüyen dizi veri yapısını temsil eden `Collection` sınıflardır. Zorunlu olmadıkça `Vector<E>` sınıfı yerine `ArrayList<E>` sınıfı kullanılmalıdır. Bu durum `Vector<E>` sınıfının dokümanlarında da açıkça belirtilmiştir. Detaylar
 şu aşamada önemsizdir.

JavaSE'de bir grup adaptör collection sınıf bulunmaktadır. Bir collection sınıfı kullanarak yazılmış collection sınıflara genel olarak `adapter collection class` denilmektedir. `Stack` sınıfı `Vector` sınıfından türetilmiş ve LIFO (Last In First Out) sistemine göre çalışan bir collection sınıftır. Bu anlamda `Stack<E>` sınıfı `Vector<E>` sınıfı gibi de davranır. Şüphesiz stack kullanmanın amacı ile stack'in vector gibi kullanılması çoğu zaman anlamsızdır. Stack veri yapısına ilişkin genel işlemler şunlardır: `push`, `pop`.

`push` stack'e ekleme yapmak anlamında (mantıksal olarak sona ekleme), `pop` ise sondaki veriyi silme anlamında kullanılır. JavaSE'deki `Stack<E>` sınıfının `pop` metodu son elemanı siler ve son elemana ilişkin referansa geri döner. `Stack<E>` sınıfının `push` metodu da eklenen elemana ilişkin referansı döndürür. `Stack` sınıfının `peek` metodu son push edilen elemana ilişkin referansa geri döner ancak elemanı silmez. `pop` ve `peek` metotları stack boş ise `EmptyStackException` fırlatır. `Stack` sınıfının `empty` isimli metodu stack'in boş olup olmadığını test etmek için kullanılabilir. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Stack;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var strStack = new Stack<String>();  
  
        while (true) {  
            var s = Console.read("Input text:");  
  
            if ("quit".equals(s))  
                break;  
  
            strStack.push(s);  
        }  
  
        while (!strStack.empty()) {  
            var str = strStack.pop();  
  
            Console.write("%s ", str);  
        }  
  
        Console.writeLine();  
    }  
}
```

Yukarıdaki örnek exception handling kullanılarak aşağıdaki gibi de yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.EmptyStackException;  
import java.util.Stack;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var strStack = new Stack<String>();  
  
        while (true) {  
            var s = Console.read("Input text:");  
  
            if ("quit".equals(s))  
                break;  
  
            strStack.push(s);  
        }  
  
        try {  
            while (true) {  
                var str = strStack.pop();  
  
                Console.write("%s ", str);  
            }  
        }  
        catch (EmptyStackException ignore) {  
            Console.writeLine();  
        }  
    }  
}
```
 
 `Stack` sınıfına ayrıca `search` isimli bir metot da eklenmiştir. `search` metodu arama yapmak için kullanılır. Bulursa bulduğu elemanın sıra numarasına geri döner. Bu sıra numarası stack'in en tepesinden (yani son eklenen elemana göre) 1'den başlar. Eleman bulunamazsa metot -1 değerine geri döner. Stack sınıfının yalnızca default ctor'u vardır.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
import java.util.Stack;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var intStack = new Stack<Integer>();  
        var random = new Random();  
  
        while (true) {  
            var val = random.nextInt(-10, 11);  
  
            if (val == 0)  
                break;  
  
            intStack.push(val);  
        }  
  
        var value = random.nextInt(-10, 11);  
        Console.writeLine("Value:%d", value);  
  
        var order = intStack.search(value);  
  
        Console.writeLine("%d%s", value, order != -1 ? " found at %d".formatted(order) : " not found");  
  
        while (!intStack.empty())  
            Console.write("%d ", intStack.pop());  
  
        Console.writeLine();  
    }  
}
```

**Sınıf Çalışması:** null değeri tutulamayan yani null değeri eklenmeye çalışıldığında `IllegalArgumentException` fırlatan `CSDArrayListNotNullable` collection sınıfını yazınız

**Açıklamalar:** 
 - Bu collection sınıfı `ArrayList` sınıfından türetilecektir.
 - Çoklu veri eklemede bir tane bile null değer varsa yine ekleme yapılmayacak ve exception fırlatılacaktır.
 - Sınıfın `ArrayList` sınıfının içerisinde bulunan tüm ctor'ları da olacaktır.

**Sınıf Çalışması:** Yalnızca `Object` sınıfından türetilen ve **dinamik** olarak büyüyebilen aşağıdaki `CSDStack` sınıfını yazınız.

```java
package org.csystem.collection;  
  
public class CSDStack<E> {
    public CSDStack()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E peek()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E pop()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E push(E item)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public int search(E item)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
}
```

**Açıklamalar:** 
 - Sınıfın public bölümünü değiştirmeden istediğiniz eklemeyi yapabilirsiniz.
 - JavaSE'nin `Stack<E>` sınıfı kullanılmayacaktır.

**Sınıf Çalışması:** Eleman sayısını ctor ile alan ve stack dolduğunda `RuntimeException` sınıfından türetilmiş `FullStackException` fırlatan aşağıdaki `CSDBoundedStack` sınıfını yazınız.

```java
package org.csystem.collection;  
  
public class CSDBoundedStack<E> {  
    public CSDBoundedStack(int size)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E peek()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E pop()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E push(E item)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public int search(E item)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
}
```

```java
package org.csystem.collection.exception;  
  
public class FullStackException extends RuntimeException {  
    //TODO  
}
```

**Açıklamalar:** Sınıfın public bölümünü değiştirmeden istediğiniz eklemeyi yapabilirsiniz.

**Sınıf Çalışması:** Tutulan en küçük elemanı `O(1)` karmaşıklıkta veren ve push ve pop işlemlerinin de en fazla `amortized O(1)` karmaşıklıkta çalıştığı aşağıdaki `CSDMinStack` sınıfını yazınız.

```java
package org.csystem.collection;  
  
import java.util.Comparator;  
  
public class CSDMinStack<E> {  
    public CSDMinStack()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E min(Comparator<? super E> comparator)  
    {  
        throw new UnsupportedOperationException("TODO: Must be O(1) cost");  
    }  
  
    public E peek()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E pop()  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public E push(E item)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
  
    public int search(E item)  
    {  
        throw new UnsupportedOperationException("TODO");  
    }  
}
```

**Açıklamalar:** Sınıfın public bölümünü değiştirmeden istediğiniz eklemeyi yapabilirsiniz.

`List<E>` arayüzünü destekleyen önemli bir collection sınıf da `LinkedList<E>` sınıfıdır. Bu sınıf tipik olarak bir bağlı listeyi (linked list) temsil eder. Bağlı liste, aralarında öncelik sonralık ilişkisi olan ancak bellekte peş peşe gelmek zorunda olmayan liste tarzı bir veri yapısıdır. Bu veri yapısında elemanlar **node**'larda tutulur. Bir node içerisinde elemanla birlikte bir sonraki elemanın bulunduğu node'un adresi de tutulur. Bağlı listeler genel olarak **doubly** ve **singly** olarak iki gruba ayrılır. Doubly linked list'lerde bir node içerisinde kendisinden önce gelen elemanın bulunduğu node'un adresi de tutulur. Singly linked list'lerde yalnızca sonraki elemanın bulunduğu node'un adresi tutulur.

 
JavaSE'de `LinkedList` sınıfı yalnızca liste tarzı bir collection sınıf değildir. Aynı zamanda başka arayüzleri de destekleyerek daha yetenekli hale getirilmiştir.
 
 Bağlı Listelere Neden Gereksinim Duyulur?

- Bağlı listelerde elemanların bellekte peş peşe olarak bulunması gerekmez. Böylece peş peşe bellek ihtiyacının karşılanamayabileceği durumda bağlı liste tercih edilir. Peş peşelik bölünmeye (fragmentation) yol açar. Bölünme de bellek verimini düşürme eğilimindedir. Özellikle, heap'de tahsis edilen diziler (ki Java'da diziler hep heap'de tahsis edilir) söz konusu olduğunda bağlı listeler daha verimli olma eğilimindedir. Bu durum Java'da çok karşımıza çıkmasa da aşağı seviyeli bazı uygulamalar için bilinmesinde fayda vardır.
- Çok sayıda delete işleminin yapıldığı durumlarda bağlı listeler tercih edilebilir. Örneğin, bir dizide bir elemanı silme işlemi kaydırma ile yapılacağından, bağlı listede silme işlemine göre maliyetlidir.
- JavaSE'de `LinkedList` sınıfı `List<E>` dışında başka arayüzleri de desteklediği için daha yeteneklidir denebilir. Örneğin, `LinkedList<E>` `Deque<E>` arayüzünü de desteklediği için `double ended queue (deque)` olarak da kullanılabilmektedir. Deque veri yapısı ve `Deque<E>` arayüzü ileride ele alınacaktır.
 
 Bağlı Listelerle Dizilerin Karşılaştırılması:

- Belli bir indeksteki elemana erişim dizilerde O(1) karmaşıklıktadır ancak bağlı listelerde belirli bir indekteki elemana erişmek O(n) karmaşıklıktadır. Bu nedenle elemana erişimin çok fazla yapıldığı sistemlerde normal dizler yada dinamik büyüyen diziler tercih edilmelidir.
- Node'u bilinen bir elemanın önüne ya da gerisine insert etme işlemi bağlı listelerde `O(1)` karmaşıklıktadır ancak dizilerde insert işlemi `O(n)` karmaşıklıktadır. Tabii, tekli bağlı listelerde bilinen bir node'un öncesine insert işlemi de `O(n)` karmaşıklıktadır. O halde insert işleminin yoğun yapıldığı durumlarda bağlı listeler tercih edilir.
- Node'u bilinen bir elemanın silinmesi bağlı listelerde `O(1)` karmaşıklıktadır ancak dizilerde `O(n)` karmaşıklıktadır. Tabii tekli bağlı listelerde silinecek düğümün değil ondan önceki düğümün adresi bilinmelidir.

	**Anahtar Notlar:** JavaSE'de `LinkedList<E>` sınıfının düğümlerine programcı erişemez. Dolayısıyla bu sınıf için düğümün adresinin bilinmesi doğrudan mümkün değildir. `List<E>` interface'i dolayısıyla insert işlemi de index yoluyla yapılır. Bu da `O(n)` karmaşıklıktadır. 
	
- Başa eleman eklemek dizilerde `O(n)` karmaşıklıktadır ancak bağlı listelerde `O(1)` karmaşıklıktadır. Benzer şekilde sona ekleme işlemi diziler için `O(n)`, bağlı listelerde `O(1)` karmaşıklıktadır.

 - Dizilerin peş peşe alana gereksinimi bazı durumlarda dezavantajlı olabilmektedir. Bağlı listeler peş peşe alana gereksinim duymazlar.
 
 - Bağlı listelerin bellekte toplam kapladığı alan dizilere göre fazladır. Ancak unutulmamalıdır ki bölünme bundan çok daha fazla belleğin kullanım dışı kalmasına yol açan bir etken olabilmektedir. Dinamik büyüyen dizi veri yapıları için `capacity` kavramı söz konusu olduğundan daha fazla yer kaplama söz konusu olabilmektedir.

JavaSE'de tipik olarak First In First Out (FIFO) kuyruk yapısını temsil eden ve `Collection<E>` arayüzünden türetilmiş `Queue<E>` arayüzü vardır. `FIFO` kuyruk sistemi elemanın sona eklenip baştan alınması anlamında olduğundan bu arayüzü destekleyen veri yapıları maliyet açısından bu yapıya uygundur. Yani, veri yapısının ilk elemanın alınması dolayısıyla silinmesinin maliyetli olabileceği durumlarda implemente edilmez. Örneğin `ArrayList` ve `Vector` sınıfları bu arayüzü impelemente etmezler.

`Queue<E>` _arayüzünün önemli bazı metotları şunlardır:_
 
 `add, offer` -> Kuyruğa eleman eklemek için kullanılırlar. `add` metodu fixed size kuyruk sistemleri için `IllegalStateException` fırlatır, `offer` metodu ise bu durumda false değerine geri döner. 

`element, peek` -> Kuyruğun başındaki elemanı silmeden döndürürler. Kuyruk boş ise `element` metodu `NoSuchElementException` fırlatır, `peek` metodu bu durumda `null` değerine geri döner.

`remove, poll` -> Kuyruğun başındaki elemanı döndürürler ve aynı zamanda silerler. Kuyruk boş ise `remove` metodu `NoSuchElementException` fırlatır, `poll` metodu bu durumda `null` değerine geri döner.

**Anahtar Notlar:** `Queue<T>` arayüzü tipik olarak `FIFO` kuyruk sistemleri için kullanılsa da başka şekilde çalışan kuyruk sistemleri de söz konusu olabilir. Bu anlamda örneğin add metodu için dokümanlarda `insert` fiili kullanılmıştır.

`PriorityQueue<T>` sınıfı öncelikli olan elemanları kuyruğun başına çeker. Bu sınıf `Queue<T>` arayüzünü implemente etmiştir. Önceliklendirme işlemini default olarak `Comparable<T>` arayüzünü kullanarak yapar. Eğer açılıma ilişkin tür `Comparable<T>` arayüzünü desteklemiyorsa ve PriorityQueue nesnesi default olarak `Comparable<T>` arayüzünü kullanıyorsa ClassCastException fırlatılır. `PriorityQueue<T>` nesnesi, `Comparator<T>` parametreli ctor'u ile yaratılmışsa karşılaştırma işlemini aldığı callback ile yapar. Bu veri yapısının kullanımına tipik bir senaryo olarak, `banka müşterilerinin sahip oldukları kredi kartı veya hesap seçeneceğine işlem önceliğine alınması` verilebilir. Bu veri yapısı işletim sistemlerinin `process management` kısmında çeşitli process'lerin önceliklendirilmesi için de kullanılmaktadır.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.device.DeviceData;  
import org.csystem.device.DeviceDataSource;  
import org.csystem.scheduler.timeout.CountDownScheduler;  
  
import java.util.PriorityQueue;  
import java.util.concurrent.TimeUnit;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var deviceDataSource = new DeviceDataSource();  
        var priorityQueue = new PriorityQueue<DeviceData>((d1, d2) -> (int)d2.getData() - (int)d1.getData());  
  
        new CountDownScheduler(10, 1, TimeUnit.SECONDS) {  
            @Override  
            public void onTick(long remainingMilliseconds)  
            {  
                var data = deviceDataSource.fecthDeviceData();  
  
                Console.writeLine("%s", data);  
                priorityQueue.offer(data);  
            }  
  
            @Override  
            public void onFinish()  
            {  
                Console.writeLine('\n');  
                while (!priorityQueue.isEmpty())  
                    Console.writeLine("%s", priorityQueue.poll());  
  
                Console.writeLine();  
            }  
        }.start();  
    }  
}
```

```java
package org.csystem.device;  
  
import lombok.Builder;  
import lombok.Getter;  
import lombok.Setter;  
import lombok.ToString;  
import lombok.experimental.Accessors;  
  
@Getter  
@Setter  
@Accessors(prefix = "m_")  
@ToString  
@Builder  
public class DeviceData {  
    private String m_name;  
    private String m_host;  
    private int m_port;  
    private Object m_data;  
}
```



İki taraftan da büyüyebilen kuyruk veri yapıları `Deque<T>` arayüzü ile temsil edilir (Double ended queue). `Deque<T>` arayüzü `Queue<T>` arayüzünden türetilmiştir. `Deque<T>` arayüzünün de kendine özgü deque'in başı (head) ile işlem yapan

```
addFirst
offerFirst
removeFirst
pollFirst
getFirst
peekFirst
```

ve sonu (tail) ile işlem yapan

```
addLast
offerLast
removeLast
pollLast
getLast
peekLast
``` 

metotları vardır. Bu metotlar ve aralarındaki ilişkiler `Queue<T>` arayüzünün metotları ve aralarındaki ilişkiler gibidir. `Deque` veri yapıları hem `FIFO` hem de `LIFO` olarak kullanılabilmektedir. Örneğin iki yarışmacı için her bir yarışı bitirdiklerindeki birinci yarışmanın sonuçlarını hep başa, ikinci yarışmacının sonuçlarını hep sona ekleyecek olalım. Bu durumda eğer `ArrayList` ya da `Vector` gibi bir veri yapısı kullanırsak, sona eklemek maliyetli olmasa da başa eklemek maliyetlidir. Bu durumda bu senaryo için bu veri yapıları uygun değildir. Tipik olarak deque veri yapısı kullanılabilir. Java'nın collection kütüphanesinde `Deque<T>` arayüzünü dolayısıyla `Queue<T>` arayüzünü impelemente etmiş olan sınıflar içerisinde `ArrayDeque<E>` ve `LinkedList<E>` sınıfları çok fazla kullanılmaktadır.

 `ArrayDeque<E>` sınıfı, `ArrayList`'in deque olarak çalışabilen yani baştan ve sondan capacity değeri kullanarak büyüyebilen veri yapısı olarak düşünülebilir. Bu veri yapısındaki pek çok işlem **amortized constant time cost** olarak yapılır. `remove`, `removeFirstOccurrence`, `removeLastOccurrence`, `contains`, `iterator` ve `remove` gibi metotlar `O(n)` karmaşıklıkta çalışırlar. `ArrayDeque<E>` sınıfı her ne kadar `ArrayList<E>`'ye benzetilebilse de liste tarzı bir collection sınıf değildir. Dolayısıyla `List<E>` arayüzünü implemente etmemiştir.

Aşağıdaki demo örnekte LinkedList sınıfı stack veri yapısı olarak kullanılmıştır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.LinkedList;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var linkedList = new LinkedList<String>();  
  
        while (true) {  
            var s = Console.read("Input text:");  
  
            if ("quit".equals(s))  
                break;  
  
            linkedList.push(s);  
        }  
  
        while (!linkedList.isEmpty()) {  
            var str = linkedList.pop();  
  
            Console.write("%s ", str);  
        }  
  
        Console.writeLine();  
    }  
}
```

Aşağıdaki demo örnekte ArrayDeque elde edilen verilere göre ayrıştırmak için kullanılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.device.DeviceData;  
import org.csystem.device.DeviceDataSource;  
  
import java.util.ArrayDeque;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var threshold = Console.readInt("Input threshold:");  
        var arrayDeque = new ArrayDeque<DeviceData>();  
        var deviceDataSource = new DeviceDataSource();  
  
        while (true) {  
            var name = Console.read("Input name:");  
  
            if ("quit".equals(name))  
                break;  
  
            var device = deviceDataSource.fetchIntDeviceData(name);  
  
            if ((int)device.getData() < threshold)  
                arrayDeque.addFirst(device);  
            else  
                arrayDeque.addLast(device);  
  
            Console.writeLine("Device:%s", device);  
        }  
  
        Console.writeLine("All devices:");  
        arrayDeque.forEach(Console::writeLine);  
    }  
}
```

```java
package org.csystem.device;  
  
import lombok.Builder;  
import lombok.Getter;  
import lombok.Setter;  
import lombok.ToString;  
import lombok.experimental.Accessors;  
  
@Getter  
@Setter  
@Accessors(prefix = "m_")  
@ToString  
@Builder  
public class DeviceData {  
    private String m_name;  
    private String m_host;  
    private int m_port;  
    private Object m_data;  
}
```


```java
package org.csystem.device;  
  
import org.csystem.util.string.StringUtil;  
  
import java.util.Random;  
import java.util.random.RandomGenerator;  
  
public class DeviceDataSource {  
    private final RandomGenerator m_randomGenerator = new Random();  
  
    private String getHost()  
    {  
        return "%d.%d.%d.%d".formatted(m_randomGenerator.nextInt(0, 256),  
                m_randomGenerator.nextInt(0, 256), m_randomGenerator.nextInt(0, 256),  m_randomGenerator.nextInt(0, 256));  
    }  
  
    private Object getOptionalData()  
    {  
        return m_randomGenerator.nextBoolean() ? StringUtil.randomText(m_randomGenerator, m_randomGenerator.nextInt(4, 6), "_?:=)_") : null;  
    }  
  
    private Object getData()  
    {  
        return m_randomGenerator.nextInt(-1000, 1000);  
    }  
  
    public DeviceData fetchIntDeviceData(String name)  
    {  
        return DeviceData.builder()  
                .name(name)  
                .host(getHost())  
                .port(m_randomGenerator.nextInt(1024, 65536))  
                .data(getData())  
                .build();  
    }  
}
```

**Sınıf Çalışması:** Yalnızca `Object` sınıfından türetilen, `Queue<E>` arayüzünü implemente eden `CSDQueue` sınıfını dinamik büyüyen dizi implementasyonu olarak yazınız ve test ediniz.

**Sınıf Çalışması:** Eleman sayısını ctor ile alan ve queue dolduğunda `RuntimeException` sınıfından türetilmiş `FullQueueException` fırlatan `CSDBoundedQueue` sınıfını yazınız ve test ediniz.
###### Hash Tabloları ile Arama (Hashing)

Hash tabloları (hash table) ile arama `indeksli arama` ile `doğrusal arama`kavramlarının bir orta noktası gibidir. Bu yöntemde bir dizi açılır. Anahtar değer, bir fonksiyona sokularak dizi indeksine dönüştürülür ve eleman o indekse yerleştirilmek istenir. Örneğin kişileri TC kimlik numaralarına göre bir hash tablosuna yerleştirmek isteyelim. Bunun için 100 elemanlı bir dizi açmış olalım. TC kimlik numarası 11 basamaklı büyük bir numaradır. Biz bu numaradan `[0, 99]` arasında bir indeks elde etmek isteyelim. Bu indeksi elde eden fonksiyona `hash fonksiyonu` denilmektedir. Örneğin 100'e bölümünden elde edilen kalan basit hash fonksiyonu olarak kullanılabilir. Bu durumda 41106234567 TC numaralı kişi bu dizinin 67'inci indeksine yerleştirilmek istenecektir. Eleman aranırken de aynı biçimde anahtardan aynı hash fonksiyonuyla dizi indeksi elde edilir ve o indekse bakılmak istenir.

Şüphesiz yukarıda açıklanan yöntemde her zaman bir çakışma (collision) olasılığı vardır. Örneğin 23445623267 TC kimlik numaralı kişi için de aynı indeks ele edilecektir. İşte hash tablosu yöntemi çakışma durumundaki stratejiye göre iki temel alt gruba ayrılmaktadır: **Açık adresleme yöntemi (Open addressing), Ayrı zincir oluşturma (Separate chaining).**

Açık adresleme yöntemi de kendi aralarında pek çok alt yönteme ayrılmaktadır:
- Linear probing
- Quadratic probing
- Double probing
En çok kullanılan çakışma çözüm yöntemi (collision resolution methods) `ayrı zincir oluşturma` yöntemidir.
###### Ayrı Zincir Oluşturma Yöntemi

Bu yöntemde N elemanlı bir dizi açılır. Fakat dizide elemanlar tutulmaz. Bu bir bağlı liste dizisidir. Yani dizinin her elemanı bir bağlı listenin head göstericisini tutar. Eleman yerleştirileceği zaman hash fonksiyonuna sokulur. Buradan bir dizi indeksi elde edilir. Sonra eleman bu indeksteki bağlı listeye eklenir. Arama yapılırken de benzer biçimde önce anahtar hash fonksiyonuna sokulur. Oradan elde edilen indeksteki bağlı listede doğrusal arama yapılır.

Bu yöntemde eleman eklemek sabit karmaşıklığa sahip bir işlemdir. Arama ise doğrusal karmaşıklıkta gözükmekle birlikte az sayıda elemana sahip dizi içerisinde yapılacağı için çok etkindir. Gerçekten de Knuth bağlı listelerdeki eleman sayısı ortalama 10'u geçmedikten sonra bu yöntemi süper bir yöntem olarak nitelendirmektedir. Eğer bağlı listedeki elemanların sayısı çok fazla olursa (yani tablo küçük kalırsa) yöntem doğusal aramaya O(N) yaklaşmaya başlar. O halde tablo uzunluğunu baştan iyi öngörmek gerekir. Örneğin ilgili sisteme ortalama 10000 eleman yerleştirilecekse bizim tabloyu 1000 civarında tutmamız uygun olur. Hash tabloları özellikle işletim sistemlerinin çekirdek (kernel) kodlamalarında çok sık karşımıza çıkmaktadır. Örneğin Linux'ta cache sistemlerinde arama yapılırken hep ayrı zincirli hash tabloları kullanılmıştır. Örneğin Linux'un buffer cache (disk cache) mekanizmasını düşünelim. Burada dosya fonksiyonları okunacak yerin disk blok adresini hesapladıktan sonra onun buffer cache içerisinde olup olmadığına bakmak ister. Blok adresleri birer tamsayıyla belirtilir. Örneğin read fonksiyonu okunacak dosya parçasınının diskin 181317'inci bloğunda olduğunu hesaplasın. Bu blok acaba cache'te midir? İşte Linux bu değeri anahtar yaparak bir hash tablosunda arama yapar. Eğer bulursa doğrudan hiç disk okuması yapmadan bilgiyi oradan alarak verir. Benzer biçimde dizin girişleri (dentry cache), inode elemanları (inode cache) hep bu biçimde cache sistemleri içerisinde saklanmaktadır.

**Hash Fonksiyonu Nasıl Olmalıdır?**
Bilindiği gibi hash fonksiyonu anahtarı dizi indeksine dönüştürmektedir. İyi bir hash fonksiyonunun şu özelliklere sahip olması beklenir:
- Tabloya yaydırmayı iyi yapmalıdır. Yani örneğin anahtar değerleri yanlı olsa bile hash fonksiyonun tabloya yansız bir biçimde eşit miktarda dağıtım yapabilecek yetenekte olması arzu edilir.
- Hash fonksiyonunun hızlı olması istenir. Çünkü eleman ekleme ve arama işlemlerinde devreye girmektedir.

Sayıdan sayı elde eden, yazıdan sayı elde eden kaliteli hash fonksiyonları için Internet'te araştırma yapılabilir. Yazıdan hash code elde eden basit bir hash fonksiyonu şu şekilde yazılabilir:


```java
public static int hash(String str)
{
	int result = 8128;
	int len = str.length();

	for (int i = 0; i < len; ++i)
		result = ((result << 5) + result) + str.charAt(i);

	return Math.abs(result % len);
}
```
###### Hash Tablolarında Açık Adresleme (Open Addressing)

Yukarıda da belirtildiği gibi açık adresleme yöntemi pek çok alt yönteme ayrılmaktadır. En çok kullanılan açık adresleme yöntemi "doğrusal yoklama (linear probing)" denilen yöntemdir. Bu yöntemde anahtardan hash fonksiyonuyla bir tablo indeksi elde edilir. O indeksteki eleman (bucket) boşsa yerleştirme oraya yapılır. Doluysa sırasıyla elemanlar üzerinde ilerlenerek ilk boş yer bulunur. Eleman ilk boş yere eklenir. Arama yapılırken aynı biçimde yine dizi indeksi elde edilir ve elemanlar sırasıyla gözden geçirilir. Tabii ilk boş eleman görüldüğünde artık durulabilir. Bu yöntemde tablonun geniş açılması önemlidir. Eğer tablo küçük kalırsa bu durumda tabloda boş elemanlar azalır. Bu da hem eleman eklerken hem de ararken zaman kaybettirir.

**Anahtar Notlar:** Hashing, burada bir özet olarak ele alınmıştır. Detaylar `Java ile Uygulama Geliştirme 2` kursunda ele alınacaktır.

**Anahtar Notlar:** JavaSE'de genel olarak, isminde `Hash` geçen veri yapıları hashing yöntemini kullanırlar.

Java'da bir sınıfa ilişkin bir **hash code** bilgisi bir convention olarak Object sınıfının hashCode metodu ile elde edilir. Object sınıfının hashCode metodu hash değerini nesnenin adresine göre verir. Bu durumda programcı ilgili sınıf için hashCode metodunu override ederek ilgili türden nesne için `hash code` değerinin ne olduğunu belirler. Java'da equals metodunun override edilmesi gereken sınıflar için hashCode metodu da override edilmelidir. Benzer şekilde hashCode metodunun override edilmesi gereken sınıflar için equals metodu da override edilmelidir Yani, equals ve hashCode metotları kesinlikle birlikte override edilmelidir. Bu metotların override edilmesi gereken sınıflara genel olarak `value class` ya da `data class` denilmektedir. Örneğin, String sınıfının her iki metodu da override edilmiştir ya da örneğin sarmalayan sınıfların da her iki metodu override edilmiştir. Genellikle bu tarz sınıflarda bu iki metot ile birlikte toString metodu da override edilir.

Peki Java'da kaliteli hash code oluşturmak için ne yapılmalıdır? Bu işlem şüphesiz programcı tarafından çeşitli yöntemlerle yapılabilir. Ancak, `Objects` sınıfının `hashCode` ve `hash` metotları ile çoğu zaman (hatta neredeyse her zaman) uygun olacak şekilde kaliteli hash code'lar üretilebilir. Objects sınıfının hash metodun Object türünden varargs parametrelidir ve birden fazla değerden hash code elde etmek için kullanılabilir. hashCode metodu ise Object parametrelidir, bir tane değerden hash code elde etmek için kullanılabilir. hash metodunun dokümantasyonuna göre bir tane değerden hash code elde etmek için hash metodu yerine hashCode metodu kullanılması önerilmektedir.

Aşağıdaki sınıfları ve hashCode metotlarını inceleyiniz

```java
package org.csystem.math;  
  
import lombok.AllArgsConstructor;  
import lombok.Getter;  
import lombok.experimental.Accessors;  
  
import java.util.Objects;  
  
import static java.lang.Math.sqrt;  
  
@AllArgsConstructor  
@Accessors(prefix = "m_")  
@Getter  
public class Complex {  
    private static final double DELTA = 0.00001;  
    private final double m_real;  
    private final double m_imag;  
      
    private static Complex add(double re1, double im1, double re2, double im2)  
    {  
       return new Complex(re1 + re2, im1 + im2);  
    }  
      
    private static Complex subtract(double re1, double im1, double re2, double im2)  
    {  
       return add(re1, im1, -re2, -im2);       
    }  
      
    public Complex()  
    {  
       m_real = m_imag = 0;  
    }  
      
    public Complex(double real)  
    {  
       m_real = real;  
       m_imag = 0;  
    }  
  
    public static Complex add(double val, Complex z)  
    {  
       return add(val, 0, z.m_real, z.m_imag);  
    }  
      
    public Complex add(Complex other)  
    {  
       return add(m_real, m_imag, other.m_real, other.m_imag);  
    }  
      
    public Complex add(double val)  
    {  
       return add(m_real, m_imag, val, 0);  
    }    
      
    public static Complex subtract(double val, Complex z)  
    {  
       return subtract(val, 0, z.m_real, z.m_imag);  
    }  
      
    public Complex subtract(Complex other)  
    {  
       return subtract(m_real, m_imag, other.m_real, other.m_imag);  
    }  
      
    public Complex subtract(double val)  
    {  
       return subtract(m_real, m_imag, val, 0);  
    }  
  
    public Complex getConjugate()  
    {             
       return new Complex(m_real, -m_imag);  
    }  
      
    public double getNorm()  
    {  
       return sqrt(m_real * m_real + m_imag * m_imag);  
    }  
      
    public double getLength()  
    {  
       return getNorm();  
    }  
  
    @Override  
    public boolean equals(Object other)  
    {  
       return other instanceof Complex z && Math.abs(m_real - z.m_real) < DELTA && Math.abs(m_imag - z.m_imag) < DELTA;  
    }  
  
    @Override  
    public int hashCode()  
    {  
       return Objects.hash(m_real, m_imag);  
    }  
  
    @Override  
    public String toString()  
    {  
       return "(%.2f, %.2f)".formatted(m_real, m_imag);  
    }  
}
```


```java
package org.csystem.math;  
  
import java.util.Objects;  
  
public class Fraction implements Comparable<Fraction>{  
    private int m_a;  
    private int m_b;  
  
    private static Fraction add(int a1, int b1, int a2, int b2)  
    {  
        return new Fraction(a1 * b2 + a2 * b1, b1 * b2);  
    }  
  
    private static Fraction subtract(int a1, int b1, int a2, int b2)  
    {  
        return add(a1, b1, -a2, b2);  
    }  
  
    private static Fraction multiply(int a1, int b1, int a2, int b2)  
    {  
        return new Fraction(a1 * a2, b1 * b2);  
    }  
  
    private static Fraction divide(int a1, int b1, int a2, int b2)  
    {  
        return multiply(a1, b1, b2, a2);  
    }  
  
    private static void check(int a, int b)  
    {  
        if (b == 0)  
            throw new IllegalArgumentException(a == 0 ? "Indeterminate" : "Undefined");  
    }  
  
    private void setSign()  
    {  
        if (m_b < 0) {  
            m_a = -m_a;  
            m_b = -m_b;  
        }  
    }  
  
    private void simplify()  
    {  
        int min = Math.min(Math.abs(m_a), m_b);  
  
        for (int i = min; i >= 2; --i)  
            if (m_a % i == 0 && m_b % i == 0) {  
                m_a /= i;  
                m_b /= i;  
                break;  
            }  
    }  
  
    private void setFields(int a, int b)  
    {  
        m_a = a;  
        m_b = b;  
    }  
  
    private void set(int a, int b)  
    {  
        if (a == 0) {  
            setFields(0, 1);  
            return;  
        }  
  
        setFields(a, b);  
        setSign();  
        simplify();  
    }  
  
    public Fraction()  
    {  
        this(0);  
    }  
  
    public Fraction(int a)  
    {  
        m_a = a;  
        m_b = 1;  
    }  
  
    public Fraction(int a, int b)  
    {  
        check(a, b);  
        set(a, b);  
    }  
  
    public int getNumerator()  
    {  
        return m_a;  
    }  
  
    public void setNumerator(int val)  
    {  
        set(val, m_b);  
    }  
  
    public int getDenominator()  
    {  
        return m_b;  
    }  
  
    public void setDenominator(int val)  
    {  
        check(m_a, val);  
        set(m_a, val);  
    }  
  
    public double getRealValue()  
    {  
        return (double) m_a / m_b;  
    }  
  
    public Fraction add(Fraction other)  
    {  
        return add(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction add(int val)  
    {  
        return add(m_a, m_b, val, 1);  
    }  
  
    public Fraction subtract(Fraction other)  
    {  
        return subtract(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction subtract(int val)  
    {  
        return subtract(m_a, m_b, val, 1);  
    }  
  
    public Fraction multiply(Fraction other)  
    {  
        return multiply(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction multiply(int val)  
    {  
        return multiply(m_a, m_b, val, 1);  
    }  
  
    public Fraction divide(Fraction other)  
    {  
        return divide(m_a, m_b, other.m_a, other.m_b);  
    }  
  
    public Fraction divide(int val)  
    {  
        return divide(m_a, m_b, val, 1);  
    }  
  
    public void inc()  
    {  
        m_a += m_b;  
    }  
  
    public void dec()  
    {  
        m_a -= m_b;  
    }  
  
    @Override  
    public int compareTo(Fraction other)  
    {  
        return m_a * other.m_b - other.m_a * m_b;  
    }  
  
    @Override  
    public boolean equals(Object other)  
    {  
        return other instanceof Fraction f && compareTo(f) == 0;  
    }  
  
    @Override  
    public int hashCode()  
    {  
        return Objects.hash(m_a, m_b);  
    }  
  
    @Override  
    public String toString()  
    {  
         return "%d%s".formatted(m_a, m_b != 1 ? " / %d = %.6f".formatted(m_b, getRealValue()) : "");  
    }  
}
```

```java
package org.csystem.math;  
  
import java.util.Objects;  
  
import static java.lang.Math.sqrt;  
  
public class MutableComplex {  
    private static final double DELTA = 0.00001;  
    private double m_real;  
    private double m_imag;  
  
    private static MutableComplex add(double re1, double im1, double re2, double im2)  
    {  
       return new MutableComplex(re1 + re2, im1 + im2);  
    }  
  
    private static MutableComplex subtract(double re1, double im1, double re2, double im2)  
    {  
       return add(re1, im1, -re2, -im2);  
    }  
  
    public MutableComplex()  
    {  
    }  
  
    public MutableComplex(double real)  
    {  
       m_real = real;  
    }  
  
    public MutableComplex(double real, double imag)  
    {  
       m_real = real;  
       m_imag = imag;  
    }  
      
    public static MutableComplex add(double val, MutableComplex z)  
    {  
       return add(val, 0, z.m_real, z.m_imag);  
    }  
      
    public MutableComplex add(MutableComplex other)  
    {  
       return add(m_real, m_imag, other.m_real, other.m_imag);  
    }  
      
    public MutableComplex add(double val)  
    {  
       return add(m_real, m_imag, val, 0);  
    }    
      
    public static MutableComplex subtract(double val, MutableComplex z)  
    {  
       return subtract(val, 0, z.m_real, z.m_imag);  
    }  
      
    public MutableComplex subtract(MutableComplex other)  
    {  
       return subtract(m_real, m_imag, other.m_real, other.m_imag);  
    }  
      
    public MutableComplex subtract(double val)  
    {  
       return subtract(m_real, m_imag, val, 0);  
    }  
      
    public void inc(double val)  
    {  
       m_real += val;  
    }  
      
    public void inc()  
    {  
       inc(1);  
    }  
      
    public void dec(double val)  
    {  
       inc(-val);  
    }  
      
    public void dec()  
    {  
       dec(1);  
    }  
      
    public MutableComplex getConjugate()  
    {             
       return new MutableComplex(m_real, -m_imag);  
    }  
      
    public double getNorm()  
    {  
       return sqrt(m_real * m_real + m_imag * m_imag);  
    }  
      
    public double getLength()  
    {  
       return getNorm();  
    }    
  
    @Override  
    public boolean equals(Object other)  
    {  
       return other instanceof MutableComplex z && Math.abs(m_real - z.m_real) < DELTA && Math.abs(m_imag - z.m_imag) < DELTA;  
    }  
  
    @Override  
    public int hashCode()  
    {  
       return Objects.hash(m_real, m_imag);  
    }  
  
    @Override  
    public String toString()  
    {  
       return "(%.2f, %.2f)".formatted(m_real, m_imag);  
    }  
}
```

```java
package org.csystem.math.geometry;  
  
import java.util.Objects;  
  
import static java.lang.Math.cos;  
import static java.lang.Math.sin;  
  
public class Point {  
    private final double m_x;  
    private final double m_y;  
  
    private static Point create(double a, double b)  
    {  
       return new Point(a, b);  
    }  
  
    private Point(double x, double y)  
    {  
       m_x = x;  
       m_y = y;  
    }  
  
    public static Point createCartesian(double x, double y)  
    {  
       return create(x, y);  
    }  
  
    public static Point createPolar(double r, double theta)  
    {  
       return create(r * cos(theta), r * sin(theta));  
    }  
  
    public double getX()  
    {  
       return m_x;  
    }  
  
    public double getY()  
    {  
       return m_y;  
    }  
  
    public double euclideanDistance()  
    {  
       return euclideanDistance(0, 0);  
    }  
      
    public double euclideanDistance(Point other)  
    {  
       return euclideanDistance(other.m_x, other.m_y);  
    }  
      
    public double euclideanDistance(double x, double y)  
    {  
       return PointCommon.euclideanDistance(m_x, m_y, x, y);  
    }    
  
    @Override  
    public boolean equals(Object other)  
    {  
       return other instanceof Point p && PointCommon.equals(m_x, m_y, p.m_x, p.m_y);  
    }  
  
    @Override  
    public int hashCode()  
    {  
       return Objects.hash(m_x, m_y);  
    }  
  
    @Override  
    public String toString()  
    {  
       return PointCommon.toString(m_x, m_y);  
    }  
}
```

```java
package org.csystem.math.geometry;  
  
import java.util.Objects;  
  
import static java.lang.Math.cos;  
import static java.lang.Math.sin;  
  
public class MutablePoint {  
    private double m_x;  
    private double m_y;  
  
    private static MutablePoint create(double a, double b)  
    {  
       return new MutablePoint(a, b);  
    }  
  
    private MutablePoint(double x, double y)  
    {  
       m_x = x;  
       m_y = y;  
    }  
  
    public static MutablePoint createCartesian(double x, double y)  
    {  
       return create(x, y);  
    }  
  
    public static MutablePoint createPolar(double r, double theta)  
    {  
       return create(r * cos(theta), r * sin(theta));  
    }  
  
    public double getX()  
    {  
       return m_x;  
    }  
  
    public void setX(double x)  
    {  
       m_x = x;  
    }  
  
    public double getY()  
    {  
       return m_y;  
    }  
  
    public void setY(double y)  
    {  
       m_y = y;  
    }  
  
    public double euclideanDistance()  
    {  
       return euclideanDistance(0, 0);  
    }  
      
    public double euclideanDistance(MutablePoint other)  
    {  
       return euclideanDistance(other.m_x, other.m_y);  
    }  
      
    public double euclideanDistance(double x, double y)  
    {  
       return PointCommon.euclideanDistance(m_x, m_y, x, y);  
    }    
      
    public void offset(double dxy)  
    {  
       offset(dxy, dxy);  
    }  
      
    public void offset(double dx, double dy)  
    {  
       m_x += dx;  
       m_y += dy;  
    }  
  
    @Override  
    public boolean equals(Object other)  
    {  
       return other instanceof MutablePoint p && PointCommon.equals(m_x, m_y, p.m_x, p.m_y);  
    }  
  
    @Override  
    public int hashCode()  
    {  
       return Objects.hash(m_x, m_y);  
    }  
  
    @Override  
    public String toString()  
    {  
       return PointCommon.toString(m_x, m_y);  
    }  
}
```

```java
package org.csystem.math.geometry;  
  
import java.util.Objects;  
  
import static java.lang.Math.PI;  
  
public class Circle {  
    protected static final double DELTA = 0.000001;  
    private double m_r;  
  
    public Circle()  
    {  
    }  
  
    public Circle(double radius)  
    {  
        setRadius(radius);  
    }  
  
    public void setRadius(double radius)  
    {  
        if (radius < 0)  
            throw new IllegalArgumentException("Radius can not be negative:%f".formatted(radius));  
  
        m_r = radius;  
    }  
  
    public double getRadius()  
    {  
        return m_r;  
    }  
  
    public double getArea()  
    {  
        return PI * m_r * m_r;  
    }  
  
    public double getCircumference()  
    {  
        return 2 * PI * m_r;  
    }  
  
    @Override  
    public boolean equals(Object other)  
    {  
        return other instanceof Circle c && Math.abs(m_r - c.m_r) < DELTA;  
    }  
  
    @Override  
    public int hashCode()  
    {  
        return Objects.hashCode(m_r);  
    }  
  
    @Override  
    public String toString()  
    {  
        return "Radius = %f, Area = %f, Circumference = %f".formatted(m_r, getArea(), getCircumference());  
    }  
}
```

```java
package org.csystem.math.geometry;  
  
import java.util.Objects;  
  
public class AnalyticalCircle extends Circle {  
    private static final double DELTA = 0.0000001;  
    private final MutablePoint m_center;  
  
    public AnalyticalCircle()  
    {  
        this(0, 0);  
    }  
  
    public AnalyticalCircle(double radius)  
    {  
        this(radius, 0, 0);  
    }  
  
    public AnalyticalCircle(double x, double y)  
    {  
        this(0, x, y);  
    }  
  
    public AnalyticalCircle(double radius, double x, double y)  
    {  
        super(radius);  
        m_center = MutablePoint.createCartesian(x, y);  
    }  
  
    public double getX()  
    {  
        return m_center.getX();  
    }  
  
    public void setX(double x)  
    {  
        m_center.setX(x);  
    }  
  
    public double getY()  
    {  
        return m_center.getY();  
    }  
  
    public void setY(double y)  
    {  
        m_center.setY(y);  
    }  
  
    public void setCenter(double x, double y)  
    {  
        setX(x);  
        setY(y);  
    }  
  
    public void offset(double dx, double dy)  
    {  
        m_center.offset(dx, dy);  
    }  
  
    public void offset(double dxy)  
    {  
        offset(dxy, dxy);  
    }  
  
    public boolean isTangent(AnalyticalCircle other)  
    {  
        return Math.abs(centersDistance(other) - getRadius() - other.getRadius()) < DELTA;  
    }  
  
    public double centersDistance(AnalyticalCircle other)  
    {  
        return m_center.euclideanDistance(other.m_center);  
    }  
  
    @Override  
    public boolean equals(Object other)  
    {  
        return other instanceof AnalyticalCircle ac && super.equals(other) && m_center.equals(ac.m_center);  
    }  
  
    @Override  
    public int hashCode()  
    {  
        return Objects.hash(m_center, getRadius());  
    }  
  
    @Override  
    public String toString()  
    {  
        return "%s, Center:%s".formatted(super.toString(), m_center);  
    }  
}
```
###### Set Arayüzü

`Set` arayüzü Matematik'teki küme kavramına ilişkin veri yapısını temsil eden collection sınıfların arayüzüdür.

Anımsanacağı gibi Matematik'te küme kavramı iki tane temel özelliğe sahiptir:
- Bir kümede eleman tekrarı olmaz. Yani bir elemandan birden fazla bulunamaz.
- Bir kümenin elemanlarının  genel olarak, eklenmesi anlamında yani öncelik sonralık anlamında sırasının önemi yoktur.

İşte `Set` arayüzü küme kavramının bu özelliklerini temsil eden collection sınıfların arayüzüdür. `Set` arayüzü `Collection` arayüzünden türetilmiştir. `Set` arayüzünü implemente eden ve en çok kullanılan iki tipik sınıf `TreeSet` ve `HashSet` collection sınıflarıdır.

`TreeSet` collection sınıfı elemanları doğal sıralı olarak (natural sort order) tutar. `TreeSet` sınıfının default ctor'u ve Collection parametreli ctor'u eklenen elemanların `Comparable` arayüzünü desteklemesini bekler. Aksi durumda ekleme işleminde (yani örneğin add metotlarının çağrılması durumunda) ClassCastException fırlatılır. `TreeSet` arayüzün `Comparator` parametreleri ctor'u sıralama işlemi için çağıracağı callback'i alır. `TreeSet` collection sınıfı eklenen elemanın aynı olup olmadığını tipik olarak ilgili türün equals metodunu çağırarak belirler. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.game.lottery;  
  
import java.util.TreeSet;  
import java.util.random.RandomGenerator;  
  
public class NumericLottery {  
    private final RandomGenerator m_randomGenerator;  
  
    public NumericLottery(RandomGenerator randomGenerator)  
    {  
        m_randomGenerator = randomGenerator;  
    }  
  
    public int [] getNumbers()  
    {  
        var numbers = new int[6];  
  
        var treeSet = new TreeSet<Integer>();  
  
        while (treeSet.size() != 6)  
            treeSet.add(m_randomGenerator.nextInt(1, 50));  
  
        int i = 0;  
  
        for (var val : treeSet)  
            numbers[i++] = val;  
  
        return numbers;  
    }  
  
    public int [][] getNumbers(int n)  
    {  
        var columns = new int[n][];  
  
        for (var i = 0; i < n; ++i)  
            columns[i] = getNumbers();  
  
        return columns;  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz. Örnekte `Complex` sınıfı `Comparable` arayüzünü desteklemediği için yani `mutually comparable` olmadığı için `ClassCastException` oluşur

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Complex>();  
        var factory = new RandomComplexFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(-5, 5);  
            Console.write("%s ", z);  
  
            if (z.getNorm() > 5)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```


Aşağıdaki demo örnekte karmaşık sayılar uzunluklarına göre artan biçimde sıralanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Complex>((z1, z2) -> Double.compare(z1.getNorm(), z2.getNorm()));  
        var factory = new RandomComplexFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(-5, 5);  
            Console.write("%s ", z);  
  
            if (z.getNorm() > 5)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine('\n');  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Aşağıdaki demo örnekte karmaşık sayılar uzunluklarına göre azalan biçimde sıralanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Complex>((z1, z2) -> Double.compare(z2.getNorm(), z1.getNorm()));  
        var factory = new RandomComplexFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(-5, 5);  
            Console.write("%s ", z);  
  
            if (z.getNorm() > 5)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine('\n');  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Aşağıdaki demo örnekte karmaşık sayılar uzunluklarına göre artan biçimde sıralanmıştır. Örnekte `Comparator` arayüzünün `comparingDouble` metodunun kullanıldığına dikkat ediniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Comparator;  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<>(Comparator.comparingDouble(Complex::getNorm));  
        var factory = new RandomComplexFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(-5, 5);  
            Console.write("%s ", z);  
  
            if (z.getNorm() > 5)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine('\n');  
        treeSet.forEach(Console::writeLine);  
    }  
}
```


Aşağıdaki demo örnekte kesirler artan biçimde sıralanmıştır. Örnekte Fraction sınıfı `Comparable` arayüzünü desteklediğinden `ClassCastException` oluşmadığına dikkat ediniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Fraction>();  
        var factory = new RandomFractionFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Aşağıdaki demo örnekte kesirler azalan biçimde sıralanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Fraction>((f1, f2) -> f2.compareTo(f1));  
        var factory = new RandomFractionFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Aşağıdaki demo örnekte kesirler azalan biçimde sıralanmıştır. Örnekte `Comparator` arayüzünü `reverseOrder` metodunun kullanıldığına dikkat ediniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Comparator;  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Fraction>(Comparator.reverseOrder());  
        var factory = new RandomFractionFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
  
    public static <T extends Comparable<T>> Comparator<T> myReverseOrder()  
    {  
        return (t1, t2) -> t2.compareTo(t1);  
    }  
}
```

`TreeSet` sınıfının `Comparable` arayüzü kullanılarak elemanları sıralayan ctor'ları ile nesne yaratıldığında null değer eklenmesi durumunda exception oluşur.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Fraction>();  
        var random = new Random();  
        var factory = new RandomFractionFactory(random);  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            treeSet.add(random.nextBoolean() ? z : null);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Aşağıdaki demo örnekte null değeri başta olacak şekilde sıralama yapılmıştır. Örnekte `Comparator`arayüzünün `nullsFirst` metodunun kullanıldığına dikkat ediniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Comparator;  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<>(Comparator.nullsFirst(Fraction::compareTo));  
        var random = new Random();  
        var factory = new RandomFractionFactory(random);  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            var isNotNull = random.nextBoolean();  
  
            if (!isNotNull)  
                Console.write("Null ");  
  
            treeSet.add(isNotNull ? z : null);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```


Aşağıdaki demo örnekte null değeri başta olacak şekilde sıralama yapılmıştır. Örnekte `Comparator`arayüzünün `nullsLast` metodunun kullanıldığına dikkat ediniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Comparator;  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<>(Comparator.nullsLast(Fraction::compareTo));  
        var random = new Random();  
        var factory = new RandomFractionFactory(random);  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            var isNotNull = random.nextBoolean();  
  
            if (!isNotNull)  
                Console.write("Null ");  
  
            treeSet.add(isNotNull ? z : null);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Yukarıdaki demo örmeke `Comparator` arayüzünün `naturalOrder` metodu kullanılarak da aşağıdaki gibi yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Comparator;  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Fraction>(Comparator.nullsLast(Comparator.naturalOrder()));  
        var random = new Random();  
        var factory = new RandomFractionFactory(random);  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            var isNotNull = random.nextBoolean();  
  
            if (!isNotNull)  
                Console.write("Null ");  
  
            treeSet.add(isNotNull ? z : null);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.Comparator;  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Fraction>(Comparator.nullsLast(Comparator.reverseOrder()));  
        var random = new Random();  
        var factory = new RandomFractionFactory(random);  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            var isNotNull = random.nextBoolean();  
  
            if (!isNotNull)  
                Console.write("Null ");  
  
            treeSet.add(isNotNull ? z : null);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

Aslında `TreeSet` sınıfı `NavigableSet` arayüzünü implemente etmiştir. Bu arayüz de `SortedSet` arayüzünden türetilmiştir. SortedSet adından da anlaşılacağı gibi sıralama (sort) yapılmasına yönelik bir anlaşma (contract) olarak düşünülebilir. NavigableSet, SortedSet'e aşağıdaki bazı önemli yetenekleri kazandırır:
- Bir değere en yakın (küçük, büyük ya da eşit) değeri bulmak. Örneğin, floor, ceiling vb)
- İlk ve son elemanlara doğrudan erişim
- İlk ve son elemanları silme.
- Sınırları belirlenebilen alt veri yapıları elde edilebilir. Örneğin, subSet, headSet, tailSet.
Buradaki erişimlerin yapısı gereği yeterince efektif olduğuna dikkat ediniz.

Aşağıdaki örneği inceleyiniz.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.Comparator;  
import java.util.Random;  
import java.util.TreeSet;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new TreeSet<Complex>(Comparator.comparingDouble(Complex::getNorm));  
        var factory = new RandomComplexFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(-5, 5);  
            Console.write("%s ", z);  
  
            if (z.getNorm() > 5)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine('\n');  
        treeSet.forEach(Console::writeLine);  
  
        var zVal = factory.createRandom(-5, 5);  
  
        Console.writeLine("Value:%s", zVal);  
  
        var floorVal = treeSet.floor(zVal);  
  
        Console.writeLine("Floor:%s", floorVal);  
    }  
}
```

`HashSet` collection sınıfı elemanları kendi algoritmasına göre bir sırada tutar. `HashSet`, elemanların tutuluş sırasını duruma göre değiştirebilmektedir.Bu sınıf, eklenen elemanın var olup olmadığının testini `equals` ve `hashCode` metotlarını çağırarak tespit eder. Eklenen ya da aranan bir eleman için equals metodu true dönen ve hashCode'u aynı olan bir eleman var kabul edilir. `HashSet` collection sınıfının iteratif olarak dolaşılması durumunda hangi sırada geleceği belirli değildir. Zaten `HashSet` collection sınıfını kullanan programcı bunu bilerek bu sınıfı seçer. Yani tipik olarak `HashSet`, `set` olması ve hızlı işlem yapılması gerek durumlar için tercih edilir. `HashSet` sınıfına ilişkin **load factor** kavramı burada ele alınmayacaktır. `HashSet` null değer tutabilmektedir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Fraction;  
import org.csystem.math.util.RandomFractionFactory;  
  
import java.util.HashSet;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new HashSet<Fraction>();  
        var factory = new RandomFractionFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(1, 10);  
            Console.write("%s ", z);  
  
            if (z.getRealValue() > 2)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```


Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.math.Complex;  
import org.csystem.math.util.RandomComplexFactory;  
  
import java.util.HashSet;  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var treeSet = new HashSet<Complex>();  
        var factory = new RandomComplexFactory(new Random());  
  
        while (true) {  
            var z = factory.createRandom(-5, 5);  
            Console.write("%s ", z);  
  
            if (z.getNorm() > 5)  
                break;  
  
            treeSet.add(z);  
        }  
  
        Console.writeLine();  
        treeSet.forEach(Console::writeLine);  
    }  
}
```

**Sınıf Çalışması:** Parametresi ile aldığı bir yazının tüm karakterlerinin farklı olup olmadığını test eden `areAllDistinct` isimli metodu `UtilLib` içerisindeki `StringUtil` sınıfına ekleyiniz.

**Test Kodları**

```java
package org.csystem.util.string;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
public class StringUtilAreAllDistinctTest {  
    @Test  
    void givenValue_whenString_thenReturnTrue()  
    {  
        String str = "ali";  
  
        Assertions.assertTrue(StringUtil.areAllDistinct(str));  
    }  
  
    @Test  
    void givenValue_whenString_thenReturnFalse()  
    {  
        String str = "halil";  
  
        Assertions.assertFalse(StringUtil.areAllDistinct(str));  
    }  
}
```

**Çözüm:**
```java
package org.csystem.util.string;  
  
import java.util.*;  
import java.util.random.RandomGenerator;  
  
public final class StringUtil {
	//...
	public static boolean areAllDistinct(String s)  
	{  
	    var hashSet = new HashSet<Character>();  
	  
	    for (int i = 0; i < s.length(); ++i)  
	       if (!hashSet.add(s.charAt(i)))  
	          return false;  
	  
	    return true;  
	}
	//...
}
```

**Sınıf Çalışması:** Parametresi ile aldığı generic türden bir dizinin tüm elemanlarının farklı olup olmadığını test eden `areAllDistinct` isimli metodu `UtilLib` içerisindeki `ArrayUtil` sınıfı içerisinde yazınız. Metodun temel türden diziler için overload'larını da ekleyiniz.

**Implemented by Ömer Başpınar**



**Sınıf Çalışması:** Parametresi ile aldığı generic türden bir `Collection`'ın tüm elemanlarının farklı olup olmadığını test eden `areAllDistinct` isimli metodu `UtilLib` içerisindeki ArrayUtil sınıfı içerisinde yazınız.

**Test Kodları:**
```java
package org.csystem.util.collection;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
import java.util.ArrayList;  
  
public class CollectionUtilAreAllDistinctTest {  
    @Test  
    void givenValue_whenCollection_thenReturnTrue()  
    {  
        var list = new ArrayList<String>();  
  
        list.add("ankara");  
        list.add("istanbul");  
        list.add("izmir");  
  
        Assertions.assertTrue(CollectionUtil.areAllDistinct(list));  
    }  
  
    @Test  
    void givenValue_whenCollection_thenReturnFalse()  
    {  
        var list = new ArrayList<String>();  
  
        list.add("ankara");  
        list.add("istanbul");  
        list.add("izmir");  
        list.add("istanbul");  
  
        Assertions.assertFalse(CollectionUtil.areAllDistinct(list));  
    }  
}
```


**Çözüm:**
```java
package org.csystem.util.collection;  
  
import java.util.Collection;  
import java.util.HashSet;  
  
public final class CollectionUtil {  
    //...  
  
    public static <E> boolean areAllDistinct(Collection<? extends E> collection)  
    {  
        return new HashSet<>(collection).size() == collection.size();  
    }  
    //...
}
```

###### Map Arayüzü

JavaSE'de `Map<K, V>` arayüzünü destekleyen bir grup collection sınıf vardır. `Map`  arayüzü herhangi bir arayüzden türetilmemiştir. Bu arayüzü destekleyen veri yapılarına (collections) literatürde `dictionary` de denilmektedir. Bu tarz collection sınıflarda bir anahtar ve karşılık geldiği değer vardır. Anahtar değeri **tekil (unique)** olarak tutulur. Bir anahtar için yeni bir değer verildiğinde, aynısından ikinci bir anahtar eklenemez. Eski anahtara karşılık gelen değer değiştirilir. Bu collection sınıflarda tipik olarak anahtar değeri `set collection` sınıfları olarak tutulur. Anahtarın var olup olmadığı kontrolü için `equals` metodu kullanılır. Eğer collection sınıf anahtar değere ilişkin set için hash veri yapısı da kullanıyorsa `equals` ile beraber `hashCode` metodu da kullanılır.

`Map` arayüzünün **put**  metodu ile anahtara karşılık gelen değer eklenebilir. put metodu anahtar daha önceden eklenmişse değerini günceller ve eski değere geri döner. Eğer anahtar daha önce eklenmemişse ekleme işleminden sonra null değerine geri döner. Bu durumda put metodunun döndürdüğü değerin null olması, eğer collection değer olarak null da tutuyorsa anahtarın olmadığı anlamına gelmiyor olabilir. `Map` arayüzünün **containsKey** metodu ile bir anahtarın daha önceden var olup olmadığı test edilebilir. Bu durumda bir anahtarın var olup olmadığına bakılması için en iyi ve en okunabilir yöntem containsKey metodunu kullanmaktır.

`Map` arayüzünün **keySet** isimli metodu anahtarlara ilişkin `Set` collection referansına geri döner. `Map` arayüzünün **values** isimli metodu ile tüm değerlere ilişkin `Collection` referansı elde edilebilir. `Map` arayüzünün **get** metodu ile, parametresi ile aldığı anahtara karşılık gelen değer elde edilir. Bu metot da eğer anahtara ilişkin değer yoksa veya anahtara ilişkin değer null ise null değerine geri döner. Yine tipik olarak anahtarın varlığı containsKey isimli metot ile test edilebilir. **size** metodu ile tutulan anahtar sayısı (yani tipik olarak eleman sayısı) elde edilebilir. **getOrDefault** metodu ilgili anahtar varsa karşılık gelen değere yoksa ikinci parametresi ile aldığı değere geri döner.

`Map` arayüzünü implemente eden collection sınıflar içerisinde en çok kullanılanları `HashMap<K, V>` ve `TreeMap<K, V>` sınıflarıdır. `HashMap` ve `TreeMap` sınıflarında, anahtarlara ilişkin `Set`collection'lar için sırasıyla `HashSet` ve `TreeSet` sınıflarını kullanırlar.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.Builder;  
import lombok.Getter;  
import lombok.Setter;  
import lombok.experimental.Accessors;  
import lombok.extern.slf4j.Slf4j;  
  
import java.time.LocalDateTime;  
import java.util.ArrayList;  
import java.util.TreeMap;  
  
@Slf4j  
class Application {  
    private static void carInfoListCallback(String plate, ArrayList<CarInfo> carInfoList)  
    {  
        Console.write("%s -> ", plate);  
        carInfoList.forEach(c -> Console.write("%s ", c.getDate()));  
        Console.writeLine();  
    }  
  
    public static void run(String[] args)  
    {  
        TreeMap<String, ArrayList<CarInfo>> carMap = new TreeMap<>();  
  
        while (true) {  
            String plate = Console.read("Input plate:");  
  
            if (plate.equals("exit"))  
                break;  
  
            if (carMap.containsKey(plate)) {  
                carMap.get(plate).add(CarInfo.builder().plate(plate).date(LocalDateTime.now()).build());  
            }  
            else {  
                ArrayList<CarInfo> list = new ArrayList<>();  
  
                list.add(CarInfo.builder().plate(plate).date(LocalDateTime.now()).build());  
                carMap.put(plate, list);  
            }  
        }  
  
        carMap.keySet().forEach(p -> carInfoListCallback(p, carMap.get(p)));  
    }  
}  
  
@Getter  
@Setter  
@Accessors(prefix = "m_")  
@Builder  
class CarInfo {  
    private String m_plate;  
    private LocalDateTime m_date;  
    //...  
}
```


Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.Builder;  
import lombok.Getter;  
import lombok.Setter;  
import lombok.experimental.Accessors;  
import lombok.extern.slf4j.Slf4j;  
  
import java.time.LocalDateTime;  
import java.util.ArrayList;  
import java.util.HashMap;  
  
@Slf4j  
class Application {  
    private static void carInfoListCallback(String plate, ArrayList<CarInfo> carInfoList)  
    {  
        Console.write("%s -> ", plate);  
        carInfoList.forEach(c -> Console.write("%s ", c.getDate()));  
        Console.writeLine();  
    }  
  
    public static void run(String[] args)  
    {  
        HashMap<String, ArrayList<CarInfo>> carMap = new HashMap<>();  
  
        while (true) {  
            String plate = Console.read("Input plate:");  
  
            if (plate.equals("exit"))  
                break;  
  
            if (carMap.containsKey(plate)) {  
                carMap.get(plate).add(CarInfo.builder().plate(plate).date(LocalDateTime.now()).build());  
            }  
            else {  
                ArrayList<CarInfo> list = new ArrayList<>();  
  
                list.add(CarInfo.builder().plate(plate).date(LocalDateTime.now()).build());  
                carMap.put(plate, list);  
            }  
        }  
  
        carMap.keySet().forEach(p -> carInfoListCallback(p, carMap.get(p)));  
    }  
}  
  
@Getter  
@Setter  
@Accessors(prefix = "m_")  
@Builder  
class CarInfo {  
    private String m_plate;  
    private LocalDateTime m_date;  
    //...  
}
```


Aslında `TreeMap` sınıfı `NavigableMap` arayüzünü implemente etmiştir. Bu arayüz de `SortedMap` arayüzünden türetilmiştir. SortedMap adından da anlaşılacağı gibi anahtarlar için sıralama (sort) yapılmasına yönelik bir anlaşma (contract) olarak düşünülebilir. NavigableMap, SortedMap'e aşağıdaki bazı önemli yetenekleri kazandırır:
- Bir değere en yakın (küçük, büyük ya da eşit) anahtar değerini bulmak. Örneğin, floor, ceiling vb)
- İlk ve son elemanlara ilişkin anahtarlara doğrudan erişim
- İlk ve son anahtarları elemanları silme.


Aşağıdaki enum sınıfını inceleyiniz

```java
package org.csystem.util.datasource.student;  
  
import java.util.NavigableMap;  
import java.util.TreeMap;  
  
public enum Score {  
    AA(91, 100, 4.00),  
    BA(82, 90, 3.50),  
    BB(73, 81, 3.00),  
    CB(64, 72, 2.50),  
    CC(55, 63, 2.00),  
    DC(50, 54, 1.50),  
    DD(45, 49, 1.00),  
    FF(0, 44, 0.00);  
  
    private static final NavigableMap<Integer, Score> ms_map = new TreeMap<>();  
  
    static {  
        for (var s : values())  
            ms_map.put(s.minGrade, s);  
    }  
  
    public final int minGrade, maxGrade;  
    public final double successValue;  
  
    Score(int minGrade, int maxGrade, double successValue)  
    {  
        this.minGrade = minGrade;  
        this.maxGrade = maxGrade;  
        this.successValue = successValue;  
    }  
  
    public static Score findScoreByGrade(int grade)  
    {  
        if (grade < 0 || grade > 100)  
            throw new IllegalArgumentException("Grade must be between 0 and 100");  
  
        return ms_map.get(ms_map.floorKey(grade));  
    }  
  
    public static Score findScoreByGrade(double grade)  
    {  
        if (grade < 0 || grade > 100)  
            throw new IllegalArgumentException("Grade must be between 0 and 100");  
  
        return findScoreByGrade((int)Math.round(grade));  
    }  
}
```

**Sınıf Çalışması:** Aşağıdaki açıklamalara göre `IStringMap<V>` arayüzünü destekleyen `StringMap<V>` sınıfını yazınız.

**Açıklamalar:**
- `StringMap<V>` sınıfının public bölümünü değiştirmeden istediğiniz eklemeyi yapabilirsiniz.
- `IStringMap<V>` arayüzünde bir değişiklik yapılmayacaktır. Bu arayüz anahtarı string olan  map collection sınıfları için implemente edilebilecektir.
- `IStringMap<V>` arayüzünün abstract metotları şu şekildedir:
	- **count:** String map içerisindeki anahtar sayısına geri dönecektir.
	- **addElement:** Metot, parametresi ile aldığı anahtar ve değeri ekleyecektir. Eğer anahtar daha önce varsa true, yoksa false değerine geri dönecektir. Anahtar değerinin null olması veya blank string olması durumunda `IllegalArgumentException` fırlatacaktır.
	- **removeElement:** Metot, parametresi ile aldığı anahtar varsa ve silebilirse true, aksi durumda false değerine geri dönecektir. Anahtar değerinin null veya blank string olması durumunda `IllegalArgumentException` fırlatacaktır.
	- **getValue(String key):** Metot, parametresi ile aldığı anahtara karşılık gelen değeri Optional olarak geri dönecektir. Anahtar değerinin null olması veya blank string olması durumunda `IllegalArgumentException` fırlatacaktır.
	- **getValue(String key, V defaultValue):** Metot, parametresi ile aldığı anahtara karşılık gelen değere geri dönecektir. Anahtar yoksa ikinci parametresi ile aldığı değere geri dönecektir. Anahtar değerinin null olması veya blank string olması durumunda `IllegalArgumentException` fırlatacaktır.

`IStringMap` arayüzü ve `StringMap` sınıfının public bölümü şu şekildedir:

```java
package org.csystem.collection;

import java.util.Optional;

public interface IStringMap<V> {
    int count();
    boolean addElement(String key, V value);
    boolean removeElement(String key);
    Optional<V> getValue(String key);
    V getValue(String key, V defaultValue);
}
```

```java
package org.csystem.collection;

import java.util.Optional;

public class StringMap<V> implements IStringMap<V> {
    @Override
    public int count()
    {
        throw new UnsupportedOperationException("Not implemented yet!...");
    }

    @Override
    public boolean addElement(String key, V value)
    {
        throw new UnsupportedOperationException("Not implemented yet!...");
    }

    @Override
    public boolean removeElement(String key)
    {
        throw new UnsupportedOperationException("Not implemented yet!...");
    }

    @Override
    public Optional<V> getValue(String key)
    {
        throw new UnsupportedOperationException("Not implemented yet!...");
    }

    @Override
    public V getValue(String key, V defaultValue)
    {
        throw new UnsupportedOperationException("Not implemented yet!...");
    }
}
```

**Çözüm:**

**Test Kodları:**
```java
package org.csystem.collection;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
public class StringMapTest {  
    @Test  
    void testAddElementNotExistsAndCount()  
    {  
        var stringMap = new StringMap<Integer>();  
        var expected = 3;  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertFalse(stringMap.addElement("Three", 3));  
        Assertions.assertEquals(expected, stringMap.count());  
    }  
  
    @Test  
    void testAddElementExists()  
    {  
        var stringMap = new StringMap<Integer>();  
        var expected = 3;  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertTrue(stringMap.addElement("One", 3));  
    }  
  
    @Test  
    void testAddElementThrowsException()  
    {  
        var stringMap = new StringMap<Integer>();  
  
  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.addElement(null, 1));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.addElement("", 1));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.addElement("   \t", 1));  
    }  
  
    @Test  
    void testRemoveElementNotExists()  
    {  
        var stringMap = new StringMap<Integer>();  
        var expected = 3;  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertFalse(stringMap.addElement("Three", 3));  
        Assertions.assertEquals(expected, stringMap.count());  
        Assertions.assertFalse(stringMap.removeElement("Four"));  
        Assertions.assertEquals(expected, stringMap.count());  
    }  
  
    @Test  
    void testRemoveElementExists()  
    {  
        var stringMap = new StringMap<Integer>();  
        var expected = 3;  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertFalse(stringMap.addElement("Three", 3));  
        Assertions.assertEquals(expected, stringMap.count());  
        Assertions.assertTrue(stringMap.removeElement("Two"));  
        Assertions.assertEquals(expected - 1, stringMap.count());  
    }  
  
    @Test  
    void testRemoveElementThrowsException()  
    {  
        var stringMap = new StringMap<Integer>();  
  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.removeElement(null));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.removeElement(""));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.removeElement("   \t"));  
    }  
  
    @Test  
    void testGetValueOptionalNotExists()  
    {  
        var stringMap = new StringMap<Integer>();  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertFalse(stringMap.addElement("Three", 3));  
        Assertions.assertTrue(stringMap.getValue("Four").isEmpty());  
    }  
  
    @Test  
    void testGetValueOptionalExists()  
    {  
        var stringMap = new StringMap<Integer>();  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertFalse(stringMap.addElement("Three", 3));  
        var opt = stringMap.getValue("One");  
        Assertions.assertTrue(opt.isPresent());  
        Assertions.assertEquals(1, opt.get());  
    }  
  
    @Test  
    void testGetValueOptionalThrowsException()  
    {  
        var stringMap = new StringMap<Integer>();  
  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.getValue(null));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.getValue(""));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.getValue("   \t"));  
    }  
  
    @Test  
    void testGetValueNotExists()  
    {  
        var stringMap = new StringMap<Integer>();  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertFalse(stringMap.addElement("Three", 3));  
        Assertions.assertEquals(4, stringMap.getValue("Four", 4));  
    }  
  
    @Test  
    void testGetValueExists()  
    {  
        var stringMap = new StringMap<Integer>();  
  
        Assertions.assertFalse(stringMap.addElement("One", 1));  
        Assertions.assertFalse(stringMap.addElement("Two", 2));  
        Assertions.assertFalse(stringMap.addElement("Three", 3));  
        Assertions.assertEquals(2, stringMap.getValue("Two", 4));  
    }  
  
    @Test  
    void testGetValueThrowsException()  
    {  
        var stringMap = new StringMap<Integer>();  
  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.getValue(null, 4));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.getValue("", 4));  
        Assertions.assertThrows(IllegalArgumentException.class, () -> stringMap.getValue("   \t", 4));  
    }  
}
```

**StringMap sınıfı:**
```java
package org.csystem.collection;  
  
import java.util.HashMap;  
import java.util.Map;  
import java.util.Optional;  
  
public class StringMap<V> implements IStringMap<V> {  
    private final Map<String, V> m_stringMap =  new HashMap<>();  
  
    private static void throwIfKeyNullOrEmpty(String key)  
    {  
        if (key == null || key.isBlank())  
            throw new IllegalArgumentException("key cannot be null or empty");  
    }  
  
    @Override  
    public int count()  
    {  
        return m_stringMap.size();  
    }  
  
    @Override  
    public boolean addElement(String key, V value)  
    {  
        throwIfKeyNullOrEmpty(key);  
  
        var result = m_stringMap.containsKey(key);  
  
        m_stringMap.put(key, value);  
  
        return result;  
    }  
  
    @Override  
    public boolean removeElement(String key)  
    {  
        throwIfKeyNullOrEmpty(key);  
  
        var result = m_stringMap.containsKey(key);  
  
        m_stringMap.remove(key);  
  
        return result;  
    }  
  
    @Override  
    public Optional<V> getValue(String key)  
    {  
        throwIfKeyNullOrEmpty(key);  
  
        return m_stringMap.containsKey(key) ? Optional.of(m_stringMap.get(key)) : Optional.empty();  
    }  
  
    @Override  
    public V getValue(String key, V defaultValue)  
    {  
        throwIfKeyNullOrEmpty(key);  
  
        return m_stringMap.getOrDefault(key, defaultValue);  
    }  
}
```

**Sınıf Çalışması:** Parametresi ile aldığı iki tane yazının anagram olup olmadığını test eden `areAnagram` isimli metodu `StringUtil` sınıfı içerisinde yazınız. 
**Anagram:** Bir yazının harflerinin yerleri değiştirilerek diğer yazı elde edilebiliyorsa bu iki yazıya anagram denir.

Örneğin:

```java
"para" ve "arap"
"brat" ve "bart"
```

**Çözüm:** İleride daha iyisi yazılacaktır
**Test Kodları:**

```java
package org.csystem.util.string;  
  
import org.junit.jupiter.api.Assertions;  
import org.junit.jupiter.api.Test;  
  
public class StringUtilAreAnagramTest {  
    @Test  
    void givenValues_whenStrings_thenAnagram()  
    {  
        String s1 = "brat";  
        String s2 = "bart";  
  
        Assertions.assertTrue(StringUtil.areAllAnagram(s1, s2));  
    }  
  
    @Test  
    void givenValues_whenStringsDifferentSizes_thenNotAnagram()  
    {  
        String s1 = "brat";  
        String s2 = "bartu";  
  
        Assertions.assertFalse(StringUtil.areAllAnagram(s1, s2));  
    }  
  
    @Test  
    void givenValues_whenStrings_thenNotAnagram()  
    {  
        String s1 = "brat";  
        String s2 = "bant";  
  
        Assertions.assertFalse(StringUtil.areAllAnagram(s1, s2));  
    }  
    //...
}
```

```java
package org.csystem.util.string;

public final class String {
	//...
	public static boolean areAllAnagram(String s1, String s2)  
	{  
	    var map = new HashMap<Character, Integer>();  
	  
	    if (s1.length() != s2.length())  
	       return false;  
	  
	    for (var i = 0; i < s1.length(); ++i) {  
	       var c = s1.charAt(i);  
	  
	       map.put(c, map.getOrDefault(c, 0) + 1);  
	    }  
	  
	    for (var i = 0; i < s2.length(); ++i) {  
	       var c = s2.charAt(i);  
	  
	       if (!map.containsKey(c))  
	          return false;  
	  
	       map.put(c, map.get(c) - 1);  
	    }  
	  
	    for (var c : map.keySet())  
	       if (map.get(c) != 0)  
	          return false;  
	  
	    return true;  
	}
	//...
}

```
###### Collection'lara ilişkin özet
 
 **Arayüzler:**

 - `Iterable<E>`: Genel dolaşıma ilişkin arayüz
 - `Collection<E>`: Collection olma anlaşması. Tipik olarak collection'lar veri transferinde kullanılır.
 - `List<E>`: Liste tarzı collection sınıfların arayüzü
 - `Queue<E>`: Kuyruk veri yapılarının arayüzü
 - `Deque<E>`: Baştan ve sondan büyütülebilen kuyruk veri yapılarının arayüzü
 - `Set<E>`: Küme tarzı veri yapılarının arayüzü
 - `Map<K, V>`: Sözlük tarzı veri yapılarının arayüzü

 **Sınıflar:**
 
 - `ArrayList<E>`: Dinamik büyüyen dizi veri yapısı
 - `Vector<E>`: Dinamik büyüyen dizi veri yapısı. Gerekmedikçe `ArrayList<E>` tercih edilmelidir
 - `LinkedList<E>`: Çift (doubly) bağlı lite veri yapısı
 - `Stack<E>`: LIFO kuyruk (stack) veri yapısı. `Vector<E>` sınıfından türetildiği unutulmamalıdır
 - `ArrayDeque<E>`: Baştan ve sondan "amortized constant time cost" olarak büyüyebilen dizi veri yapısı
 - `PriorityQueue<E>`: Önceliklendirmeye olarak çalışan kuyruk sistemi
 - `TreeSet<E>`: Elemanları sıralı (sorted) olarak tutan küme tarzı veri yapısı
 - `HashSet<E>`: Hash tablosu kullanan küme tarzı veri yapısı
 - `TreeMap<K, V>`: Anahtar değerleri tipik olarak `TreeSet<E>` ile tutan sözlük tarzı veri yapısı
 - `HashMap<K, V>`: Anahtar değerleri tipik olarak `HashSet<E>` ile tutan sözlük tarzı veri yapısı

Buna göre bu bölümde ele alınan veri yapılarına ilişkin arayüzler ve sınıflardan oluşan genel UML sınıf şeması aşağıdaki gibidir:

![Collections](./media/Collections.png)



**Sınıf Çalışması:** Parametresi ile aldığı generic türden iki `Iterable`'ın kesişimi (aynı olanlar), farkı (farklı olan elemanları) ve birleşimini (ortak elemanlardan bir tane olacak şekilde), tüm elemanların birleşimini `Collection` olarak döndüren sırasıyla `intersection`, `except`, `union` ve `unionAll` metotlarını `UtilLib` içerisindeki `CollectionUtil` sınıfı içerisinde yazınız.
##### Dokümantasyon Oluşturma

Java'da dokümantasyon oluşturmak için JDK ile birlikte resmi olarak gelen **javadoc** programı kullanılır. Bu program, kod içerisindeki belirli kurallara göre yazılmış yorum satırlarını okuyarak HTML formatında açıklayıcı ve kolay kullanılabilen dokümanlar üretir. Özellikle büyük projelerde, ekip çalışmasında ve açık kaynak projelerde oldukça önemlidir.

Dokümantasyon oluşturmanın bazı önemli avantajları şunlardır:
- Kodun okunabilirliğini/algılanabilirliğini artırır.
* API’ler için profesyonel dokümantasyon oluşturulabilir.
* Geliştiriciler arasında iletişimi kolaylaştırır.
* Kodun nasıl kullanılacağını açıklar.

javadoc yorum satırları `/** ... */` şeklinde yazılır ve çeşitli annotationlar kullanılarak dokümantasyon yapılır.

Çok kullanılan javadoc annotation'ları şunlardır:

| Annotation | Anlamı                   |
| ---------- | ------------------------ |
| `@author`  | Kodun yazarı             |
| `@version` | Versiyon bilgisi         |
| `@param`   | Metot parametreleri      |
| `@return`  | Geri dönüş değeri        |
| `@throws`  | Fırlatılan hatalar       |
| `@see`     | İlgili diğer sınıf/metot |
| `@since`   | Hangi versiyonda eklendi |

Terminal üzerinden javadoc oluşturma
Terminal üzerinden:

```bash
javadoc -d doc <tür adı>/*.java
```

Açıklama:

* `-d doc` → Çıktı klasörü
* `*.java` → Tüm Java dosyaları

Oluşan HTML dosyalarını tarayıcıda açılabilir. Bununla birlikte IntelliJ ve Eclipse gibi popüler IDE'lerin kullanıcı arayüzleri üzerinden de javadoc çalıştırılabilir.

###### HTML Kullanımı

JavaDoc, HTML destekler. Bu sayede daha zengin dokümantasyon yazılabilir. Örneğin:

```java
/**
 * <p>This method saves the user to database</p>
 *
 * <ul>
 *   <li>Oğuz Karan</li>
 *   <li>oguzkaran@csystem.org</li>
 * </ul>
 *
 * @param user user to save
 * @return <b>true</b> if successfully saved
 */
public boolean save(User user) 
{
    //...
}
```

Doküman oluştururken bazı HTML etiketleri (tag) kullanılabilir:
* `<p>`, `<b>`, `<i>`
* `<ul>`, `<li>`
* `<code>`, `<pre>`


Kod içerisinde bağlantı oluşturmak yani referans vermek için şu etiketler kullanılabilir: **@link, @linkplain**. `link` kod fontunda, `linkplain` ise normal metin olarak gösterir. Örneğin:

```java
/**
 * This method uses {@link UserService} class.
 * For more information you can look that method: {@linkplain UserService#getUserById(int)}
 */
```

**@inheritDoc** ile override edilen bir metot için taban sınıfın dokümantasyonu kullanılır. **@Override** edilen metodlarda üst sınıfın JavaDoc’unu kullanır. Örneğin:

```java
@Override
/**
 * {@inheritDoc}
 */
public void process()
{
	//...
}
```

Custom Tag (Özel Etiket) tanımlanabilir. Örneğin:

```java
/**
 * Creates a user
 *
 * @apiNote That method can be used with admin rights.
 * @implSpec That is not thread safe.
 */
```

Yaygın özel etiketler:
* `@apiNote` → API kullanıcıları için not
* `@implSpec` → implementasyon detayları
* `@implNote` → geliştirici notları

Kod örneği eklemek için **@code** kullanılabilir. Örneğin:

```java
/**
 * Code snippet
 *
 * <pre>
 * {@code
 * User user = new User("Ali");
 * userService.save(user);
 * }
 * </pre>
 */
```

`@code` → inline
`<pre>` → blok kod

##### Stream API

Stream API Java 8 ile eklenmiştir. Buradaki stream kavramı, I/O stream'lerden genel olarak farklıdır. Stream'ler bir veri kaynağı (data source) üzerinde hızlı ve kolay biçimde işlemler yapılmasını sağlar. Stream'lerin temel özellikleri şunlardır
 - Stream'ler veri tutmazlar.
 - Stream'ler kaynak veri üzerinde değişiklik yapmazlar.
 - Stream'ler fonksiyonel programlama tekniğine uygun olarak tasarlanmışlardır. Bu anlamda çeşitli metotları fonksiyonel arayüzler ile callback alacak biçimde tasarlanmışlardır.
 - Stream'ler bir diziyi, bir collection sınıfı veya I/O Channel'ı kaynak veri olarak kullanabilir. Yani bunlardan "stream" elde edilebilir.
 - Stream API içerisinde çeşitli işlemleri `paralel olarak (parallel computing)` yapabilen **parallel streams** bulunur.
 - Stream işlemleri zincir (fluent) biçiminde yapılabilir.
 
 Stream işlemleri (stream operations/operators) iki gruba ayrılır: **terminal operations/operators, intermediate operations/operators**
 
 - `Terminal Operations`: Çağrıldıklarında tüm zincir çalıştırılır.
 - `Intermediate Operations`: Terminal işlemi olmadan yapılamayan işlemlerdir (lazy evaluation). Bu işlemlere ilişkin metotlar "stream" referanslarına geri dönerler. Bu metotlar eğer callback alıyorlarsa bu callback'ler bu metotlar çağrıldığında arka planda çağrılmaz. Terminal işlemine ilişkin bir metot çağrıldığında önceden ara işlemlerde belirlenen callback'ler ile işlem yapılır. Yani callback'ler bu aşamada çağrılır.

 Stream kullanılırken yazılan zincire içsel olarak **stream pipeline** denir. Bir stream pipleline sıfır ya da daha fazla ara işlem ve en fazla bir tane terminal işlemi içerebilir. Şüphesiz terminal işlemi içermeyen bir "stream pipeline" yazılabilse de bir etkisi olmaz.
 
 Bir stream, bir pipeline ile kullanılır. Yani bir stream elde edildiğinde açılır (open) ve terminal işlemi sonrasında kapatılır (close).
 
 Stream referansları collection sınıflar için `Collection<E>` arayüzünün stream metodu ile elde edilebilir.
 
Stream interface'leri `AutoCloseable` arayüzünden türetilmiştir. Terminal işlemleri genel olarak bir stream için close işlemini yapar. Yani pipeline içerisinde terminal işlemi yapılmış bir stream referansı ile tekrar pipeline oluşturulamaz.
 
Stream API için temel arayüzler şunlardır:

```
Stream<T>
IntStream
DoubleStream
LongStream
```

 Bir stream referansı genel olarak aşağıdakilerden biri ile elde edilebilir:
 
 - `Collection<E>` arayüzünün `stream` metodu ile `Stream<E>` elde edilebilir
 - Bir diziden stream `Arrays` sınıfının `stream` metotlarından elde edilebilir
 - Stream, IntStream, DoubleStream ve LongStream arayüzlerinin static bazı metotları (factory methods) ile elde edilebilir. Bunlardan bazıları şunlardır: `of`, `generate`, `iterate` vb.
 - Intermediate işlemlere ilişkin metotlardan elde edilebilir.
 - Bazı utility sınıflar ile elde edilebilir.
 
 O zaman stream arayüzlerinin metotları için şunlar genel olarak söylenebilir:
 
 - Static olan ve bir stream arayüz referansına geri dönen metotlar pipeline başlatmak içindir.
 - Non-static olan ve bir stream arayüz referansına geri dönen metotlar intermediate işlemlere ilişkindir
 - Non-static olan ve bir stream arayüz referansına geri dönmeyen metotlar terminal işlemlere ilişkindir
 - Ve diğerleri

 `Collection<E>` arayüzünün default olarak bildirilmiş stream metodu ile bir collection sınıftan stream elde edilebilir. generic türden, double türden, int türden ve long türden bir diziden stream elde etmek için stream arayüzlerinin `vararg` parametreli of static (factory) metotları kullanılabilir. Ayrıca `Arrays` sınıfının `stream` metotları kullanılarak da ilgili türden dizilerden stream referansları elde edilebilir.

 Stream arayüzlerinin `filter` metotları aldıkları **predicate** fonksiyonel arayüzlerine göre koşula uyanları içeren stream referansına geri dönerler. Döndürülen stream referansları filter'in çağrıldığı referans ile aynı türdendir.

Stream arayüzlerinin `forEach` metotları aldıkları **consumer callback**'e ilişkin işlemleri tüm elemanlar için yapar. Bu metot bir **terminal** metodudur ve geri dönüş değeri yoktur. Bu metot ile birlikte stream pipeline'a ilişkin tüm intermediate işlemler yapılarak elde edilen elemanlar consumer arayüzlerine ilişkin `accept` metotlarına argüman olarak geçirilir.

Aşağıdaki demo örnekte komut satırından alınan stok miktarından daha fazla stoğu olan ürünler listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, int stock)  
    {  
        productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > stock)  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, Integer.parseInt(args[1])), () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Stock value must be an integer number!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örnekte komut satırından alınan `minStock` ve `maxStock` değerlerine göre `[minStock, maxStock]` aralığında stoğa sahip ürünler listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, int minStock, int maxStock)  
    {  
        productFactory.PRODUCTS.stream()  
                .filter(p -> minStock <= p.getStock() && p.getStock() <= maxStock)  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, Integer.parseInt(args[1]), Integer.parseInt(args[2])), () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Stock value must be an integer number!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örnek aşağıdaki gibi de yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, int minStock, int maxStock)  
    {  
        productFactory.PRODUCTS.stream()  
                .filter(p -> minStock <= p.getStock())  
                .filter(p -> p.getStock() <= maxStock)  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, Integer.parseInt(args[1]), Integer.parseInt(args[2])), () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Stock value must be an integer number!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki demo örnekte komut satırından alınan `minCost` ve `maxCost` değerlerine göre `[minCost, maxCost]` aralığında maliyete sahip ürünler listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal minCost, BigDecimal maxCost)  
    {  
        productFactory.PRODUCTS.stream()  
                .filter(p -> minCost.compareTo(p.getCost()) <= 0)  
                .filter(p -> p.getCost().compareTo(maxCost) <= 0)  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, new BigDecimal(args[1]), new BigDecimal(args[2])), () -> Console.Error.writeLine("Data not exist!..."));  
        }
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örnekte komut satırından alınan `minDate` ve `maxDate` değerlerine göre `(minDate, maxDate)` aralığında doğan çalışanlar listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
  
import java.io.IOException;  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.time.format.DateTimeParseException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var minDate = LocalDate.parse(args[1], formatter);  
            var maxDate = LocalDate.parse(args[2], formatter);  
            var staffs = factory.getStaffAsArray();  
  
            Arrays.stream(staffs)  
                    .filter(s -> s.getBirthDate().isAfter(minDate))  
                    .filter(s -> s.getBirthDate().isBefore(maxDate))  
                    .forEach(Console::writeLine);  
        }  
        catch (DateTimeParseException ignore) {  
            Console.Error.writeLine("Invalid date format");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örnekte komut satırından alınan `minYear` ve `maxYear` değerlerine göre `[minYear, maxYear]` aralığında doğan çalışanlar listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
  
import java.io.IOException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffs = factory.getStaffAsArray();  
            var minYear = Integer.parseInt(args[1]);  
            var maxYear = Integer.parseInt(args[2]);  
  
            Arrays.stream(staffs)  
                    .filter(s -> minYear <= s.getBirthDate().getYear())  
                    .filter(s -> s.getBirthDate().getYear() <= maxYear)  
                    .forEach(Console::writeLine);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Year values must be numeric");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki demo örnekte komut satırından alınan `SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY` biçimindeki yazılardan biri şeklinde alınan haftanın günü bilgisine göre ilgili günde izni olan çalışanlar listelenmektedir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
  
import java.io.IOException;  
import java.time.DayOfWeek;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffs = factory.getStaffAsArray();  
            var restWeekDay = DayOfWeek.valueOf(args[1]);  
  
            Arrays.stream(staffs)  
                    .filter(s -> s.getRestDay() == restWeekDay)  
                    .forEach(Console::writeLine);  
        }  
        catch (IllegalArgumentException ignore) {  
            Console.Error.writeLine("Invalid weekday format");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örnekte komut satırından alınan `SUN, MON, TUE, WED, THU, FRI, SAT` biçimindeki yazılardan biri şeklinde alınan haftanın günü bilgisine göre ilgili günde izni olan çalışanlar listelenmektedir. Örnekte alınan değerlerin geçerliliği kontrol edilmektedir. Değerler yalnızca belirtildiği gibi alınabilmektedir.

**Not:** Kontrol işlemi Stream API ile de yapılabilir. İlgili metotlar ileride ele alınacaktır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
  
import java.io.IOException;  
import java.time.DayOfWeek;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static boolean isValid(String restDay)  
    {  
        if (restDay.length() != 3)  
            return false;  
  
        for (var dow : DayOfWeek.values())  
            if (dow.toString().contains(restDay))  
                return true;  
  
        return false;  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
  
            if (isValid(args[1])) {  
                var factory = StaffFactory.loadFromTextFile(args[0]);  
                var staffs = factory.getStaffAsArray();  
  
                Arrays.stream(staffs)  
                        .filter(s -> s.getRestDay().toString().startsWith(args[1]))  
                        .forEach(Console::writeLine);  
            }  
            else  
                Console.writeLine("Wrong rest day");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Stream arayüzlerinin **mapXXX** metotları ilgili stream'e ilişkin verilerden başka bir stream elde etmek için kullanılır (mapping). Bu metotlar tipik olarak `Function` grubu fonksiyonel arayüz referansları ile callback alırlar.

Aşağıdaki demo örnekte komut satırından alınan `minDate` ve `maxDate` değerlerine göre `(minDate, maxDate)` aralığında doğan çalışanların isimleri listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffInfo;  
  
import java.io.IOException;  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.time.format.DateTimeParseException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffs = factory.getStaffAsArray();  
            var minDate = LocalDate.parse(args[1], formatter);  
            var maxDate = LocalDate.parse(args[2], formatter);  
  
            Arrays.stream(staffs)  
                    .filter(s -> s.getBirthDate().isAfter(minDate))  
                    .filter(s -> s.getBirthDate().isBefore(maxDate))  
                    .map(StaffInfo::getName)
                    .forEach(Console::writeLine);  
        }  
        catch (DateTimeParseException ignore) {  
            Console.Error.writeLine("Invalid date format");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örnekte komut satırından alınan `minDate` ve `maxDate` değerlerine göre `(minDate, maxDate)` aralığında doğan çalışanların yaşları listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffInfo;  
  
import java.io.IOException;  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.time.format.DateTimeParseException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffs = factory.getStaffAsArray();  
            var minDate = LocalDate.parse(args[1], formatter);  
            var maxDate = LocalDate.parse(args[2], formatter);  
  
            Arrays.stream(staffs)  
                    .filter(s -> s.getBirthDate().isAfter(minDate))  
                    .filter(s -> s.getBirthDate().isBefore(maxDate))  
                    .mapToDouble(StaffInfo::getAge)  
                    .forEach(Console::writeLine);  
        }  
        catch (DateTimeParseException ignore) {  
            Console.Error.writeLine("Invalid date format");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Uygulamanın farklı katmanları veya farklı sistemleri arasında veri taşımak amacıyla kullanılan, iş kuralları (business logic ya da davranışları da denebilir) içermeyen bir nesneye **Data Transfer Object (DTO)** denir. DTO, önemli bir pattern'dir. Burada açıklanan varlıklar NYPT'de sınıflar olarak düşünülebilir. Örneğin, bir öğrencinin bilgileri ve aldığı dersler ayrı nesnelerle tutuluyorsa ve bunları içeren tek bir nesne isteniyorsa tipik olarak bu pattern kullanılır. 

Aşağıdaki demo örnekte komut satırından alınan `minDate` ve `maxDate` değerlerine göre `(minDate, maxDate)` aralığında doğan çalışanların isimleri ve yaşları DTO kullanılarak listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffNameAgeDTO;  
  
import java.io.IOException;  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.time.format.DateTimeParseException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffs = factory.getStaffAsArray();  
            var minDate = LocalDate.parse(args[1], formatter);  
            var maxDate = LocalDate.parse(args[2], formatter);  
  
            Arrays.stream(staffs)  
                    .filter(s -> s.getBirthDate().isAfter(minDate))  
                    .filter(s -> s.getBirthDate().isBefore(maxDate))  
                    .map(s -> new StaffNameAgeDTO(s.getName(), s.getAge()))  
                    .forEach(Console::writeLine);  
        }  
        catch (DateTimeParseException ignore) {  
            Console.Error.writeLine("Invalid date format");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki demo örnekte komut satırından alınan `minDate` ve `maxDate` değerlerine göre `(minDate, maxDate)` aralığında doğan çalışanların isimleri ve izin günleri DTO kullanılarak listelenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffNameRestDayDTO;  
  
import java.io.IOException;  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.time.format.DateTimeParseException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffs = factory.getStaffAsArray();  
            var minDate = LocalDate.parse(args[1], formatter);  
            var maxDate = LocalDate.parse(args[2], formatter);  
  
            Arrays.stream(staffs)  
                    .filter(s -> s.getBirthDate().isAfter(minDate))  
                    .filter(s -> s.getBirthDate().isBefore(maxDate))  
                    .map(s -> new StaffNameRestDayDTO(s.getName(), s.getRestDay()))  
                    .forEach(Console::writeLine);  
        }  
        catch (DateTimeParseException ignore) {  
            Console.Error.writeLine("Invalid date format");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

**Soru:** Komut satırından alınan kaynak dizin (source) ve hedef (target) dizin yol bilgilerine (path) göre kaynak dizin içerisinde yalnızca dosyaları hedef dizine kopyalayan uygulamayı açıklamalara göre yazınız

**Açıklamalar:**
- Kaynak yol bilgisi yoksa veya dizin değilse ayrı uygun mesajlar verilecektir.
- Hedef yol bilgisi varsa uygun mesaj verilecek ve kopyalama işlemi yapılmayacaktır.
- Kaynak dizin içerisindeki dizin dışında kalan dosyalar hedef dizine kopyalanacaktır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.File;  
import java.io.IOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.util.Arrays;  
import java.util.Objects;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void copyFile(Path filePath, Path destPath)  
    {  
        try {  
            Files.copy(filePath, destPath);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred while copying file:%s", e.getMessage());  
        }  
    }  
  
    private static void copy(Path srcPath, Path destPath)  
    {  
        try {  
            Files.createDirectories(destPath);  
            var files = Objects.requireNonNull(new File(srcPath.toAbsolutePath().toString()).listFiles(), "IO error occurred while copying files to path:%s".formatted(srcPath));  
  
            Arrays.stream(files)  
                    .filter(f -> !f.isDirectory())  
                    .forEach(f -> copyFile(f.toPath(), destPath.resolve(Path.of(f.getName()))));  
        }  
        catch (NullPointerException e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred while creating directory:%s", e.getMessage());  
        }  
    }  
  
    private static void doIfSourceIsDirectory(Path srcPath, Path destPath)  
    {  
        if (Files.notExists(destPath))  
            copy(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s already exists. Copy operation can not be started", destPath);  
    }  
  
    private static void doCopy(Path srcPath, Path destPath)  
    {  
        if (Files.exists(srcPath)) {  
            if (Files.isDirectory(srcPath))  
                doIfSourceIsDirectory(srcPath, destPath);  
            else  
                Console.Error.writeLine("%s is not a directory", srcPath);  
        }  
        else  
            Console.Error.writeLine("%s not found", srcPath);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 2, "Wrong number of arguments");  
  
        try {  
            var srcPath = Path.of(args[0]);  
            var destPath = Path.of(args[1]);  
  
            doCopy(srcPath, destPath);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```


Yukarıdaki örnek listFiles metodunun `FileNameFilter` parametreli overload'u ile aşağıdaki gibi yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.File;  
import java.io.IOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.Objects.requireNonNull;  
  
@Slf4j  
class Application {  
    private static void copyFile(Path filePath, Path destPath)  
    {  
        try {  
            Files.copy(filePath, destPath);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred while copying file:%s", e.getMessage());  
        }  
    }  
  
    private static void copy(Path srcPath, Path destPath)  
    {  
        try {  
            Files.createDirectories(destPath);  
            var files = new File(srcPath.toAbsolutePath().toString()).listFiles((d, n) -> !new File(d, n).isDirectory());  
  
            requireNonNull(files, "IO error occurred while copying files to path:%s".formatted(srcPath));  
  
            Arrays.stream(files)  
                    .forEach(f -> copyFile(f.toPath(), destPath.resolve(Path.of(f.getName()))));  
        }  
        catch (NullPointerException e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred while creating directory:%s", e.getMessage());  
        }  
    }  
  
    private static void doIfSourceIsDirectory(Path srcPath, Path destPath)  
    {  
        if (Files.notExists(destPath))  
            copy(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s already exists. Copy operation can not be started", destPath);  
    }  
  
    private static void doCopy(Path srcPath, Path destPath)  
    {  
        if (Files.exists(srcPath)) {  
            if (Files.isDirectory(srcPath))  
                doIfSourceIsDirectory(srcPath, destPath);  
            else  
                Console.Error.writeLine("%s is not a directory", srcPath);  
        }  
        else  
            Console.Error.writeLine("%s not found", srcPath);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 2, "Wrong number of arguments");  
  
        try {  
            var srcPath = Path.of(args[0]);  
            var destPath = Path.of(args[1]);  
  
            doCopy(srcPath, destPath);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örnek Files sınıfının **newDirectoryStream** metotları ile de yapılabilir. Bu metotlar **DirectoryStream** arayüz referansına geri dönerler. Bu arayüz isminde geçen `Stream` Java 8 ile dahil edilen Stream API ile karıştırılmamalıdır. Zaten, bu metot ve bu arayüz `Files` sınıfı ile birlikte yani Java 1.7 ile dahil edilmiştir. Bu arayüz `Iterable` arayüzünden türetilmiştir.

Yukarıdaki örnek `DirectoryStream` metodu kullanılarak aşağıdaki gibi yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.IOException;  
import java.nio.file.Files;  
import java.nio.file.NotDirectoryException;  
import java.nio.file.Path;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void copyFile(Path filePath, Path destPath)  
    {  
        try {  
            Files.copy(filePath, destPath);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred while copying file:%s", e.getMessage());  
        }  
    }  
  
    private static void createDestDirectory(Path destPath)  
    {  
        try {  
            Files.createDirectories(destPath);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred while creating directory:%s", e.getMessage());  
        }  
    }  
  
    private static void copy(Path srcPath, Path destPath)  
    {  
        try (var dirStream = Files.newDirectoryStream(srcPath, p -> !Files.isDirectory(p))) {  
            createDestDirectory(destPath);  
            dirStream.forEach(p -> copyFile(p, destPath.resolve(p.getFileName())));  
        }  
        catch (NotDirectoryException ignore) {  
            Console.Error.writeLine("%s is not a directory", srcPath);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while copying files to path:%s", srcPath);  
        }  
    }  
  
    private static void doIfSourceIsDirectory(Path srcPath, Path destPath)  
    {  
        if (Files.notExists(destPath))  
            copy(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s already exists. Copy operation can not be started", destPath);  
    }  
  
    private static void doCopy(Path srcPath, Path destPath)  
    {  
        if (Files.exists(srcPath))  
            doIfSourceIsDirectory(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s not found", srcPath);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 2, "Wrong number of arguments");  
  
        try {  
            var srcPath = Path.of(args[0]);  
            var destPath = Path.of(args[1]);  
  
            doCopy(srcPath, destPath);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```

**Anahtar Notlar:** Bir dizinin tamamının dolaşılabilmesi için içinde bulunan dizinlerin de recursive bir biçimde dolaşılması gerekir. Dizin dolaşılması işlemi pratikte çok kullanıldığından Files sınıfında **walk** ve **walkFileTree** metotları bulundurulmuştur. Bu metotlar dizin ağacını recursive bir biçimde dolaşırlar. `walk` metodu Java 8 ile eklenmiştir. `walkFileTree` metodu ise Files sınıfı ile birlikte Java 1.7'de eklenmiştir. Özel bir durum yoksa yeni nesil programlama açısından `walk` metodunun kullanılması önerilir.

**Soru:** Komut satırından alınan kaynak dizin (source) ve hedef (target) dizin yol bilgilerine (path) göre kaynak dizini hedef dizin içerisine kopyalayan programı aşağıdaki açıklamalara göre yazınız.

**Açıklamalar:**
- Kaynak yol bilgisi yoksa veya dizin değilse ayrı uygun mesajlar verilecektir.
- Hedef yol bilgisi varsa uygun mesaj verilecek ve kopyalama işlemi yapılmayacaktır.


```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.IOException;  
import java.nio.file.Files;  
import java.nio.file.NotDirectoryException;  
import java.nio.file.Path;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void copyFile(Path filePath, Path destPath)  
    {  
        try {  
            Files.copy(filePath, destPath);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred while copying file:%s", e.getMessage());  
        }  
    }  
  
    private static void copy(Path srcPath, Path destPath)  
    {  
        try {  
            Files.walk(srcPath).forEach(p -> copyFile(p, destPath.resolve(srcPath.relativize(p))));  
        }  
        catch (NotDirectoryException ignore) {  
            Console.Error.writeLine("%s is not a directory", srcPath);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while copying files to path:%s", srcPath);  
        }  
    }  
  
    private static void doIfSourceIsDirectory(Path srcPath, Path destPath)  
    {  
        if (Files.notExists(destPath))  
            copy(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s already exists. Copy operation can not be started", destPath);  
    }  
  
    private static void doCopy(Path srcPath, Path destPath)  
    {  
        if (Files.exists(srcPath))  
            doIfSourceIsDirectory(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s not found", srcPath);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 2, "Wrong number of arguments");  
  
        try {  
            var srcPath = Path.of(args[0]);  
            var destPath = Path.of(args[1]);  
  
            doCopy(srcPath, destPath);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örnek `Files` sınıfının `walkFileTree` metodu ile aşağıdaki gibi yapılabilir. Aslında bu örnek özelinde `walk` metodu daha iyi bir çözümdür. Durumu göstermek için `walkFileTree` kullanılarak yazılmıştır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.IOException;  
import java.nio.file.FileVisitResult;  
import java.nio.file.FileVisitor;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.attribute.BasicFileAttributes;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static FileVisitor<Path> createFileVisitor(Path srcPath, Path destPath)  
    {  
        return new FileVisitor<>() {  
            @Override  
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException  
            {  
                Files.createDirectories(destPath.resolve(srcPath.relativize(dir)));  
  
                return FileVisitResult.CONTINUE;  
            }  
  
            @Override  
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException  
            {  
                Files.copy(file, destPath.resolve(srcPath.relativize(file)));  
  
                return FileVisitResult.CONTINUE;  
            }  
  
            @Override  
            public FileVisitResult visitFileFailed(Path file, IOException e)  
            {  
                Console.Error.writeLine("Error while visiting file:%s", e.getMessage());  
  
                return FileVisitResult.TERMINATE;  
            }  
  
            @Override  
            public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException  
            {  
                return FileVisitResult.CONTINUE;  
            }  
        };  
    }  
  
    private static void copy(Path srcPath, Path destPath)  
    {  
        try {  
            Files.walkFileTree(srcPath, createFileVisitor(srcPath, destPath));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while copying files to path:%s", srcPath);  
        }  
    }  
  
    private static void doIfSourceIsDirectory(Path srcPath, Path destPath)  
    {  
        if (Files.notExists(destPath))  
            copy(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s already exists. Copy operation can not be started", destPath);  
    }  
  
    private static void doIfSourceExists(Path srcPath, Path destPath)  
    {  
        if (Files.isDirectory(srcPath))  
            doIfSourceIsDirectory(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s is not a directory", srcPath);  
    }  
  
    private static void doCopy(Path srcPath, Path destPath)  
    {  
        if (Files.exists(srcPath))  
            doIfSourceExists(srcPath, destPath);  
        else  
            Console.Error.writeLine("%s not found", srcPath);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 2, "Wrong number of arguments");  
  
        try {  
            var srcPath = Path.of(args[0]);  
            var destPath = Path.of(args[1]);  
  
            doCopy(srcPath, destPath);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```


**Soru:** Komut satırından alınan bir dizine ilişkin yol bilgisine göre dizinin (directory) uzunluğunu 
(size) bulan programı yazınız.
**Açıklamalar:** 
- Dizin dolaşımı için `Files` sınıfının `walkFileTree` metodu kullanılacaktır.
- Alınan yol bilgisi yoksa veya bir dizin belirtmiyorsa uygun mesajlar verilecektir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.IOException;  
import java.nio.file.FileVisitResult;  
import java.nio.file.FileVisitor;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.attribute.BasicFileAttributes;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static long ms_length;  
  
    private static FileVisitor<Path> createFileVisitor()  
    {  
        return new FileVisitor<>() {  
            @Override  
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException  
            {  
                log.debug("Visiting directory: {}", dir);  
                return FileVisitResult.CONTINUE;  
            }  
  
            @Override  
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException  
            {  
                log.debug("\tVisiting file: {}", file);  
                ms_length += Files.size(file);  
  
                return FileVisitResult.CONTINUE;  
            }  
  
            @Override  
            public FileVisitResult visitFileFailed(Path file, IOException e)  
            {  
                Console.Error.writeLine("Error while visiting file:%s", e.getMessage());  
  
                return FileVisitResult.TERMINATE;  
            }  
  
            @Override  
            public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException  
            {  
                return FileVisitResult.CONTINUE;  
            }  
        };  
    }  
  
    private static void calculate(Path path)  
    {  
        try {  
            if (Files.isDirectory(path)) {  
                Files.walkFileTree(path, createFileVisitor());  
                Console.writeLine("Length:%d", ms_length);  
            }  
            else  
                Console.Error.writeLine("%s is not a directory", path);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while calculating:%s", path);  
        }  
    }  
  
    private static void doCalculate(Path path)  
    {  
        if (Files.exists(path))  
            calculate(path);  
        else  
            Console.Error.writeLine("%s not found", path);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
        try {  
            var path = Path.of(args[0]);  
  
            doCalculate(path);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.io.file.FileUtil;  
  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void calculate(Path path)  
    {  
        try {  
            if (Files.isDirectory(path))  
                Console.writeLine("Length:%d", FileUtil.dirSize(path));  
            else  
                Console.Error.writeLine("%s is not a directory", path);  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO error occurred while calculating:%s", path);  
        }  
    }  
  
    private static void doCalculate(Path path)  
    {  
        if (Files.exists(path))  
            calculate(path);  
        else  
            Console.Error.writeLine("%s not found", path);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
        try {  
            var path = Path.of(args[0]);  
  
            doCalculate(path);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```

**Soru:** Komut satırından alınan yol bilgisine göre, dizin ise dizini dosya ise dosyayı silen programı yazınız
**Açıklamalar:** 
- Dizin dolaşımı için `Files` sınıfının `walkFileTree` metodu kullanılacaktır.
- Alınan yol bilgisi yoksa uygun mesaj verilecektir.
- Alınan yol bilgisi bir dizin belirtiyorsa silinip silinmemesine yönelik mesaj verilecek ve yanıta göre işlem yapılacaktır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.IOException;  
import java.nio.file.FileVisitResult;  
import java.nio.file.FileVisitor;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.attribute.BasicFileAttributes;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static FileVisitor<Path> createFileVisitor()  
    {  
        return new FileVisitor<>() {  
            @Override  
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException  
            {  
                log.debug("Visiting directory: {}", dir);  
                return FileVisitResult.CONTINUE;  
            }  
  
            @Override  
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException  
            {  
                log.debug("\tVisiting file: {}", file);  
                Files.delete(file);  
                return FileVisitResult.CONTINUE;  
            }  
  
            @Override  
            public FileVisitResult visitFileFailed(Path file, IOException e)  
            {  
                Console.Error.writeLine("Error while visiting file:%s", e.getMessage());  
  
                return FileVisitResult.TERMINATE;  
            }  
  
            @Override  
            public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException  
            {  
                log.debug("Leaving and deleting directory: {}", dir);  
                Files.delete(dir);  
                return FileVisitResult.CONTINUE;  
            }  
        };  
    }  
  
    private static char getOption(Path dir)  
    {  
        char c;  
  
        do  
            c = Console.readChar("Are you sure to delete that directory '%s'?".formatted(dir));  
        while (c != 'Y' && c != 'y' && c != 'N' && c != 'n');  
  
        return c;  
    }  
  
    private static void delete(Path path)  
    {  
        try {  
            if (Files.isDirectory(path)) {  
                var option = getOption(path);  
  
                if (option == 'Y' || option == 'y') {  
                    Files.walkFileTree(path, createFileVisitor());  
                    Console.writeLine("Directory %s deleted successfully", path);  
                }  
            }  
            else {  
                Files.delete(path);  
                Console.writeLine("File %s deleted successfully", path);  
            }  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while calculating:%s", path);  
        }  
    }  
  
    private static void doDelete(Path path)  
    {  
        if (Files.exists(path))  
            delete(path);  
        else  
            Console.Error.writeLine("%s not found", path);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
        try {  
            var path = Path.of(args[0]);  
  
            doDelete(path);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.io.file.FileUtil;  
  
import java.io.IOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static char getOption(Path dir)  
    {  
        char c;  
  
        do  
            c = Console.readChar("Are you sure to delete that directory '%s'?".formatted(dir));  
        while (c != 'Y' && c != 'y' && c != 'N' && c != 'n');  
  
        return c;  
    }  
  
    private static void delete(Path path)  
    {  
        try {  
            if (Files.isDirectory(path)) {  
                var option = getOption(path);  
  
                if (option == 'Y' || option == 'y') {  
                    FileUtil.deleteDir(path);  
                    Console.writeLine("Directory %s deleted successfully", path);  
                }  
            }  
            else {  
                Files.delete(path);  
                Console.writeLine("File %s deleted successfully", path);  
            }  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while calculating:%s", path);  
        }  
    }  
  
    private static void doDelete(Path path)  
    {  
        if (Files.exists(path))  
            delete(path);  
        else  
            Console.Error.writeLine("%s not found", path);  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
        try {  
            var path = Path.of(args[0]);  
  
            doDelete(path);  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred: %s", e.getMessage());  
        }  
    }  
}
```



Stream arayüzlerinin **anyMatch**, **noneMatch** ve **allMatch** isimli metotları aldıkları predicate callback'e ilişkin koşula göre `boolean` türüne geri dönerler. `anyMatch` metodu aldığı predicate'a ilişkin koşula uyan en az bir tane eleman varsa true aksi durumda false değerine geri döner. `noneMatch` metodu, hiç bir eleman aldığı predicate'a ilişkin koşula uymuyorsa true, aksi durumda false değerine geri döner. `allMatch` metodu, tüm elemanlar aldığı predicate'a ilişkin koşula uyuyorsa true, aksi durumda false değerine geri döner. Aslında bu 3 metot birbirleri yerine kullanılabilir ancak **okunabilirlik/algılanabilirlik** açısından en uygunu duruma göre seçilmelidir.

Aşağıdaki örnekte stokta bulunmayan (stock <= 0) ürünün var olması ya da olmamasına göre uygun mesaj verilmiştir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        if (productFactory.PRODUCTS.stream().anyMatch(p -> p.getStock() <= 0))  
            Console.writeLine("There exists at least one product not in stock");  
        else  
            Console.writeLine("All products are in stock");  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stokta bulunmayan (stock <= 0) ürünün var olması ya da olmamasına göre uygun mesaj verilmiştir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        if (productFactory.PRODUCTS.stream().allMatch(p -> p.getStock() > 0))  
            Console.writeLine("All products are in stock");  
        else  
            Console.writeLine("There exists at least one product not in stock");  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stokta bulunmayan (stock <= 0) ürünün var olması ya da olmamasına göre uygun mesaj verilmiştir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        if (productFactory.PRODUCTS.stream().noneMatch(p -> p.getStock() <= 0))  
            Console.writeLine("All products are in stock");  
        else  
            Console.writeLine("There exists at least one product not in stock");  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki demo örnekte komut satırından alınan `SUN, MON, TUE, WED, THU, FRI, SAT` biçimindeki yazılardan biri şeklinde alınan haftanın günü bilgisine göre ilgili günde izni olan çalışanlar listelenmektedir. Örnekte alınan değerlerin geçerliliği kontrol edilmektedir. Değerler yalnızca belirtildiği gibi alınabilmektedir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
  
import java.io.IOException;  
import java.time.DayOfWeek;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var dayOfWeekStream = Arrays.stream(DayOfWeek.values());  
  
            if (args[1].length() == 3 && dayOfWeekStream.anyMatch(d -> d.toString().contains(args[1]))) {  
                var factory = StaffFactory.loadFromTextFile(args[0]);  
                var staffs = factory.getStaffAsArray();  
  
                Arrays.stream(staffs)  
                        .filter(s -> s.getRestDay().toString().startsWith(args[1]))  
                        .forEach(Console::writeLine);  
            }  
            else  
                Console.writeLine("Wrong rest day");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Stream arayüzlerinin **peek** metodu aldığı `Consumer` callback ile ilgili işlemleri yapan bir intermediate operation'dır. Bu metot `forEach`metodunun intermediate operation biçimi olarak düşünülebilir.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
  
import java.io.IOException;  
import java.time.DayOfWeek;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var dayOfWeekStream = Arrays.stream(DayOfWeek.values());  
  
            if (args[1].length() == 3 && dayOfWeekStream.peek(Console::writeLine).anyMatch(d -> d.toString().contains(args[1]))) {  
                var factory = StaffFactory.loadFromTextFile(args[0]);  
                var staffs = factory.getStaffAsArray();  
  
                Arrays.stream(staffs)  
                        .filter(s -> s.getRestDay().toString().startsWith(args[1]))  
                        .forEach(Console::writeLine);  
            }  
            else  
                Console.writeLine("Wrong rest day");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


**Anahtar Notlar:** Stream'e ilişkin bazı işlemler için dokümantasyonda **short-circuiting** terimi kullanılmaktadır. Bu işlem aslında ilgili operatör için işlemin tamamlanması durumunda tüm veriye bakılması gerekmediği anlamındadır. `anyMatch, allMatch ve nonMatch` metotları bu şekildedir. Bu metotlar aldıkları koşula göre  verinin tamamını dolaşmadan sonlanabilirler. Örneğin, `anyMatch` metodu aldığı koşulu sağlayan bir eleman için hemen geri döner. Benzer şeklide allMatch metodu da aldığı koşulu sağlamayan bir eleman için hemen geri döner. Böylesi metotların durumu dokümantasyonda da belirtilmektedir.

Stream arayüzlerinin **count** metodu ile ilgili stream'e ilişkin toplam veri/bilgi sayısına geri döner. Bu metodun geri dönüş değeri long türdendir.

Aşağıdaki demo örnekte komut satırından alınan `SUN, MON, TUE, WED, THU, FRI, SAT` biçimindeki yazılardan biri şeklinde alınan haftanın günü bilgisine göre ilgili günde izni olan çalışanlar sayı elde edilmektedir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
  
import java.io.IOException;  
import java.time.DayOfWeek;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var dayOfWeekStream = Arrays.stream(DayOfWeek.values());  
  
            if (args[1].length() == 3 && dayOfWeekStream.anyMatch(d -> d.toString().contains(args[1]))) {  
                var factory = StaffFactory.loadFromTextFile(args[0]);  
                var staffs = factory.getStaffAsArray();  
  
                var count = Arrays.stream(staffs)  
                        .filter(s -> s.getRestDay().toString().startsWith(args[1]))  
                        .count();  
  
                Console.writeLine("Absent people count:%s", count);  
            }  
            else  
                Console.writeLine("Wrong rest day");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`count` metodu ilgili değeri, stream'e ilişkin kaynağın durumuna göre efektif bir şekilde alma eğilimindedir. Örneğin, stream'in kaynağında bu bilgi tutuluyorsa (List, dizi vb) ilgili pipeline'da bu bilgiyi doğrudan elde edebilir. Bu durum implementasyona bağlıdır. Dokümanlarda da bu durum belirtilmiştir. Bu işleme göre aşağıdaki örnekte `peek` metoduna ilişkin callback hiç çağrılmayabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Arrays;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var list = Arrays.asList("A", "B", "C", "D");  
        var count = list.stream().peek(System.out::println).count();  
  
        Console.writeLine("Count:%s", count);  
    }  
}
```

Örnek `count` metodunun Java SE resmi dokümanlarından alınmıştır.

Stream arayüzülerinin **takeWhile** metodu ile, aldığı predicate callback'e ilişkin koşul gerçeklendiği sürece stream elde edilir. `takeWhile` metodu tipik while döngü deyime benzetilebilir, yerine kullanılabilir.

Aşağıdaki örnekte int türden bir dizi içerisindeki ilk asal sayıya kadar olan sayıların kaç tane olduğu bilgisi elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.NumberFactory;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.io.IOException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var numberFactory = NumberFactory.loadFromTextFile(args[0]);  
            var numbers = numberFactory.getNumbers();  
  
            var count = Arrays.stream(numbers)  
                    .takeWhile(n -> !NumberUtil.isPrime(n))  
                    .count();  
  
            Console.writeLine("Count:%s", count);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stokta bulunmayan ilk ürüne kadar kaç tane ürün olduğu bilgisi elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var count = productFactory.PRODUCTS.stream().takeWhile(p -> p.getStock() > 0).count();  
  
        Console.writeLine("Count:%s", count);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Bazı stream'ler sonsuz işlem yaparlar. Bu tarz stream'lere **infinite stream** de denilmektedir. Sonsuz stream'leri sonlandırmak için bazı ara işlemlere yönelik metotlar vardır ya da bazı sonsuz stream'ler üreten metotların koşul parametreleri ile ilgili stream sonlandırılabilir. 

Stream arayüzülerinin **generate** metotları parametresi ile aldığı supplier callback ile verilen değerlere ilişkin sonsuz stream üretir. **limit** metodu parametresi ile aldığı sayı kadar elemanın bulunduğu stream referansına geri döner. Bu metot tipik olarak sonsuz stream'ler ile belirli sayıda işlem yapmak için kullanılabilir.

Aşağıdaki örnekte komut satırından int türden sayı alınan sayı kadar int türden asal sayı üretilmektedir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var count = Integer.parseInt(args[0]);  
            var random = new Random();  
              
            IntStream.generate(random::nextInt).filter(NumberUtil::isPrime).limit(count).forEach(Console::writeLine);  
        }  
        catch (NumberFormatException e) {  
            Console.Error.writeLine("Invalid count value");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte klavyeden sıfır girilene kadar alınan pozitif sayıların kaç tane olduğu bilgisi elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var count = IntStream.generate(() -> Console.readInt("Input a number:"))
                .takeWhile(n -> n != 0)  
                .filter(n -> n > 0)  
                .count();  
  
        Console.writeLine("Count:%s", count);  
    }  
}
```

Stream arayüzlerinin **findFirst** metotları ilgili Stream'in ilk elemanına geri döner. Stream boş olabileceği için bu metotların geri dönüş değerleri ilgili optional sınıfı türündendir. `findFirst` metodu bir `short-circuiting terminal operation` biçiminde işlem yapmaktadır.

Aşağıdaki örnekte stokta bulunmayan ilk ürün elde edilmektedir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var opt = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() <= 0)  
                        .findFirst();  
  
        opt.ifPresentOrElse(p -> Console.writeLine("First product not in stock:%s", p), () -> Console.writeLine("All products are in stock"));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte ilgili aralıkta ilk üretilen asal sayı elde edilmektedir. Örnekte asal sayı üretilemezse sonsuz stream devam edecektir, dolayısıyla findFirst metodu geri dönmeyecektir. Bu durumda `ifPresentOrElse` metodunun ikinci parametresine geçilen callable çağrılmayacaktır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 2, "Wrong number of arguments");  
  
        try {  
            var a = Integer.parseInt(args[0]);  
            var b = Integer.parseInt(args[1]);  
            var random = new Random();  
  
            var valueOpt = IntStream.generate(() -> random.nextInt(a, b))  
                    .peek(v -> log.info("Generated value: {} ", v))  
                    .filter(NumberUtil::isPrime)  
                    .findFirst();  
  
            valueOpt.ifPresentOrElse(p -> Console.writeLine("First generated prime number:%d", p), () -> Console.Error.writeLine("No prime number generated"));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
  
    }  
}
```

Aşağıdaki örnekte komut satırından satırından değer kadar üretilen sayılar içerisindeki ilk asal sayı elde edilmektedir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 3, "Wrong number of arguments");  
  
        try {  
            var n = Integer.parseInt(args[0]);  
            var a = Integer.parseInt(args[1]);  
            var b = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            var valueOpt = IntStream.generate(() -> random.nextInt(a, b))  
                    .peek(v -> log.info("Generated value: {} ", v))  
                    .limit(n)  
                    .filter(NumberUtil::isPrime)  
                    .findFirst();  
  
            valueOpt.ifPresentOrElse(p -> Console.writeLine("First generated prime number:%d", p), () -> Console.Error.writeLine("No prime number generated"));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
  
    }  
}
```

Stream arayüzlerinin **findAny** metotları ilgili Stream'in bir elemanına geri döner. Stream boş olabileceği için bu metotların geri dönüş değerleri ilgili optional sınıfı türündendir.  Bu metodun hangi elemanı vereceği çeşitli durumlara bağlı olarak değişebilmektedir. Bu durumların detayları burada ele alınmayacaktır. Bu metodun eşdeğer stream'ler için aynı sonucu vereceği garanti değildir. Zaten amaç da garanti olmamasıdır. `findAny` metodu bir `short-circuiting terminal operation` biçiminde işlem yapmaktadır.

Aşağıdaki örnekte stokta bulunmayan herhangi bir ürün elde edilmektedir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var opt = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() <= 0)  
                .findAny();  
  
        opt.ifPresentOrElse(p -> Console.writeLine("First product not in stock:%s", p), () -> Console.writeLine("All products are in stock"));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte komut satırından satırından değer kadar üretilen sayılar içerisindeki herhangi bir asal sayı elde edilmektedir. 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        checkLengthEquals(args.length, 3, "Wrong number of arguments");  
  
        try {  
            var n = Integer.parseInt(args[0]);  
            var a = Integer.parseInt(args[1]);  
            var b = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            var valueOpt = IntStream.generate(() -> random.nextInt(a, b))  
                    .peek(v -> log.info("Generated value: {} ", v))  
                    .limit(n)  
                    .filter(NumberUtil::isPrime)  
                    .findAny();  
  
            valueOpt.ifPresentOrElse(p -> Console.writeLine("First generated prime number:%d", p), () -> Console.Error.writeLine("No prime number generated"));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
  
    }  
}
```


Stream arayüzlerinin **reduce** metotları stream'e ilişkin verilerin kümülatif olarak bir işleme sokulmasını sağlar ve bu işlemin sonucunu döndürür. Bu metodun `BinaryOperator` parametreli overload'u aldığı callback ile tüm verileri işleme sokar. Tek parametreli overload'u ilk değer olarak stream'in ilk elemanını alır. Stream boş olabileceğinden bu overload, optional referansına geri döner. İki parametreli overload'u ilk değeri de parametre olarak alır. Bu durumda bu metot doğrudan ilgili işlemin sonucuna geri döner.

Aşağıdaki örnekte stokta bulunan ürünlere ilişkin total değer (kar-zarar durumu) elde edilmiştir. Örnekte reduce metoduna lambda ifadesi durumu anlatmak için yazılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var totalOpt = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .map(p -> p.getPrice().subtract(p.getCost()).multiply(BigDecimal.valueOf(p.getStock())))  
                .reduce((r, v) -> r.add(v));  
  
        totalOpt.ifPresentOrElse(t -> Console.writeLine("Total stock available:%s", t), () -> Console.writeLine("There is no product in stock"));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örnek aşağıdaki gibi method reference kullanılarak daha okunabilir/algılanabilir olarak yazılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var totalOpt = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .map(p -> p.getPrice().subtract(p.getCost()).multiply(BigDecimal.valueOf(p.getStock())))  
                .reduce(BigDecimal::add);  
  
        totalOpt.ifPresentOrElse(t -> Console.writeLine("Total stock available:%s", t), () -> Console.writeLine("There is no product in stock"));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stokta bulunan ürünlere ilişkin total değer (kar-zarar durumu) elde edilmiştir. Örnekte toplama işlemi sıfır değerinden başlatılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var total = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .map(p -> p.getPrice().subtract(p.getCost()).multiply(BigDecimal.valueOf(p.getStock())))  
                .reduce(BigDecimal.ZERO, BigDecimal::add);  
  
        Console.writeLine("Total:%s", total);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback, () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stokta bulunan, birim fiyatı, komut satırından alınan minPrice ve maxPrice arasında kalan ürünlerin stok toplamı elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal minPrice, BigDecimal maxPrice)  
    {  
        var totalStockOpt = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .filter(p -> minPrice.compareTo(p.getPrice()) <= 0)  
                .filter(p -> p.getPrice().compareTo(maxPrice) <= 0)  
                //.peek(p -> log.info("{}", p))  
                .mapToLong(ProductInfo::getStock)  
                .reduce(Long::sum);  
  
        totalStockOpt.ifPresentOrElse(t -> Console.writeLine("Total stock:%s", t), () -> Console.writeLine("There is no product in stock"));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, new BigDecimal(args[1]), new BigDecimal(args[2])),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values for price(s)");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`IntStream, LongStream ve DoubleStream` arayüzlerinin **sum** metotları ile stream'e ilişkin değerlerin toplamı elde edilebilir. sum metotlarının yaklaşık eşdeğerleri şu şekildedir:

```java
IntStream -> reduce(0, Integer::sum);
LongStream -> reduce(0L, Long::sum);
DoubleStream -> reduce(0., Double::sum);
```

Aşağıdaki örnekte stokta bulunan, birim fiyatı, komut satırından alınan minPrice ve maxPrice arasında kalan ürünlerin stok toplamı elde edilmiştir
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal minPrice, BigDecimal maxPrice)  
    {  
        var totalStock = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .filter(p -> minPrice.compareTo(p.getPrice()) <= 0)  
                .filter(p -> p.getPrice().compareTo(maxPrice) <= 0)  
                .peek(p -> log.info("{}", p))  
                .mapToLong(ProductInfo::getStock)  
                .sum();  
  
        Console.writeLine("%s", totalStock > 0 ? "Total stock:%s".formatted(totalStock) : "There is no product in stock");  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, new BigDecimal(args[1]), new BigDecimal(args[2])),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values for price(s)");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örnekte komut satırından alınan n, a ve b değerleri için `[a, b)` aralığında üretilen int türden n tane rassal sayının çarpımı elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var n = Integer.parseInt(args[0]);  
            var a = Integer.parseInt(args[1]);  
            var b = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            var result = LongStream.generate(() -> random.nextInt(a, b))  
                    .limit(n)  
                    .peek(v -> log.info("Value:{}", v))  
                    .reduce(1, (r, v) -> r * v);  
  
            Console.writeLine("Result:%d", result);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte komut satırından `yyyy-MM-dd` formatında alınan `minDate` ve `maxDate` değerleri için `(minDate, maxDate)` aralığında bir tarihte işe girmiş olan çalışanların isimleri aralarında `, ` olacak şekilde birleştirilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffInfo;  
  
import java.io.IOException;  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var minDate = LocalDate.parse(args[1], DateTimeFormatter.ISO_LOCAL_DATE);  
            var maxDate = LocalDate.parse(args[2], DateTimeFormatter.ISO_LOCAL_DATE);  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffs = factory.getStaffAsArray();  
  
            var namesOpt = Arrays.stream(staffs)  
                    .filter(s -> s.getEntryDate().isAfter(minDate))  
                    .filter(s -> s.getEntryDate().isBefore(maxDate))  
                    .peek(s -> log.info("{}", s))  
                    .map(StaffInfo::getName)  
                    .reduce("%s, %s"::formatted);
  
            namesOpt.ifPresentOrElse(str -> Console.writeLine("Names:%s", str), () -> Console.writeLine("No staff found"));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

**IntStream** ve **LongStream** arayüzlerinin **range** metotları, parametresi ile aldığı a ve b değerleri için `[a, b)` aralığındaki sayılara ilişkin stream referansına geri döner. **rangeClosed** metotları ise parametresi ile aldığı a ve b değerleri için `[a, b]` aralığındaki sayılara ilişkin stream referansına geri döner. Bu metotlar tipik olarak birer birer artan `for` döngüsüne eşdeğerdir.

Aşağıdaki örnekte komut satırından alınan a ve b değerleri için `[a, b)` aralığındaki sayılar stdout'a gönderilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var a = Integer.parseInt(args[0]);  
            var b = Integer.parseInt(args[1]);  
  
            IntStream.range(a, b).forEach(i -> Console.write("%d ", i));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid bound value(s)");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte komut satırından alınan a ve b değerleri için `[a, b]` aralığındaki sayılar stdout'a gönderilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var a = Integer.parseInt(args[0]);  
            var b = Integer.parseInt(args[1]);  
  
            IntStream.rangeClosed(a, b).forEach(i -> Console.write("%d ", i));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid bound value(s)");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte komut satırından alınan a ve b değerleri için `[a, b]` aralığındaki asal sayılar stdout'a gönderilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var a = Integer.parseInt(args[0]);  
            var b = Integer.parseInt(args[1]);  
  
            IntStream.rangeClosed(a, b)  
                    .filter(NumberUtil::isPrime)  
                    .forEach(i -> Console.write("%d ", i));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid bound value(s)");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        IntStream.range(0, 26).map(i -> 'A' + i).forEach(cp -> Console.write("%c", (char)cp));  
        Console.writeLine();  
        IntStream.range(0, 26).map(i -> 'a' + i).forEach(cp -> Console.write("%c", (char)cp));  
        Console.writeLine();  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        IntStream.rangeClosed('A', 'Z').forEach(cp -> Console.write("%c", (char)cp));  
        Console.writeLine();  
        IntStream.rangeClosed('a', 'z').forEach(cp -> Console.write("%c", (char)cp));  
        Console.writeLine();  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        IntStream.range(0, 65536).forEach(cp -> Console.write("%c ", (char)cp));  
        Console.writeLine();  
    }  
}
```

Aşağıdaki örnekte komut satırından alınan int türden bir sayının factorial değeri long türden elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var n = Integer.parseInt(args[0]);  
            var result = LongStream.rangeClosed(2, n).reduce(1, (r, v) -> r * v);  
  
            Console.writeLine("%d! = %d", n, result);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid value");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte komut satırından alınan int türden bir sayının factorial değeri BigInteger türden elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.math.BigInteger;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var n = Integer.parseInt(args[0]);  
            var result = IntStream.rangeClosed(2, n)  
                    .mapToObj(BigInteger::valueOf)  
                            .reduce(BigInteger.ONE, BigInteger::multiply);  
  
            Console.writeLine("%d! = %s", n, result);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid value");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Stream arayüzlerinin **iterate** metotları ile tipik olarak iterasyon işlemleri yapılır. Bu metotların iki parametreli overload'ları birinci parametresi ile aldıkları başlangıç (seed) değerinden itibaren ikinci parametresi ile aldıkları `unary operator` callable değerine göre iterasyon yapar. Sonsuz stream olarak çalışır. 3 parametreli overload'ları birinci parametresi ile aldıkları başlangıç değerinden itibaren ikinci parametresi ile aldıkları predicate sağlandığı sürece üçüncü parametresi ile aldıkları callback'e ilişkin iterasyonu yapar.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var a = Integer.parseInt(args[0]);  
            var n = Integer.parseInt(args[1]);  
            var s =  Integer.parseInt(args[2]);  
  
            var result = IntStream.iterate(a, v -> v + s)  
                    .peek(v -> log.info("value:{}", v))  
                    .limit(n).sum();  
  
            Console.writeLine("result:%d", result);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid value(s)");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stdin'den girilen int türden bir sayının asal olup olmadığı belirlenmiş ve uygun mesajlar verilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var a = Console.readInt("Input a number:");  
  
        if (a > 1 && IntStream.iterate(2, v -> v <= a / 2, i -> i + 1).allMatch(v -> a % v != 0))  
            Console.writeLine("%d is a prime number", a);  
        else  
            Console.writeLine("%d is not a prime number", a);  
  
        Console.writeLine();  
    }  
}
```


Aşağıdaki örnekte komut satırından alınan int türden bir sayının factorial değeri BigInteger türden elde edilmiştir. Örneğin iterate metodu ile yapılmıştır. Şüphesiz rangeClosed metodu ile yapılması daha yalındır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.math.BigInteger;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var n = Integer.parseInt(args[0]);  
            var result = IntStream.iterate(2, i -> i <= n, i -> i + 1)  
                    .mapToObj(BigInteger::valueOf)  
                    .reduce(BigInteger.ONE, BigInteger::multiply);  
  
            Console.writeLine("%d! = %s", n, result);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid value");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte komut satırından alınan dosyaya komut satırından alınan sayı kadar rassal olarak üretilmiş byte değerleri eklenmektedir (append)

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.FileNotFoundException;  
import java.io.FileOutputStream;  
import java.io.IOException;  
import java.util.Random;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
  
@Slf4j  
class Application {  
    private static void addBytesCallback(FileOutputStream fos, Random random)  
    {  
        try {  
            byte v = (byte) random.nextInt(-128, 128);  
  
            Console.write("%d ", v);  
            fos.write(v);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while adding random byte:%s", e.getMessage());  
        }  
    }  
  
    private static void writeFile(String path, int count) throws IOException  
    {  
        try (var fos = new FileOutputStream(path, true)) {  
            Random r = new Random();  
  
            IntStream.range(0, count).forEach(i -> addBytesCallback(fos, r));  
            Console.writeLine();  
        }  
        catch (FileNotFoundException ignore) {  
            Console.Error.writeLine("Error occurred while creating file:%s", path);  
        }  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(2, args.length, "Wrong number of arguments");  
  
        try {  
            var count = Integer.parseInt(args[1]);  
  
            if (count < 1)  
                throw new NumberFormatException();  
  
            writeFile(args[0], count);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Count must be a positive integer");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örnekte komut satırından alınan dosyadan, komut satırından chunk değeri ile blok blok okuma yapılmaktadır. İleride daha yalın olarak yazılacaktır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.io.FileInputStream;  
import java.io.FileNotFoundException;  
import java.io.IOException;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static int readByteCallback(FileInputStream fis, byte [] buf)  
    {  
        int result = -1;  
  
        try {  
            result = fis.read(buf);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("Error occurred while reading data");  
        }  
  
        return result;  
    }  
  
    private static void processByteCallback(int result, byte [] buf)  
    {  
        IntStream.range(0, result - 1)  
                .mapToObj(i -> "%d, ".formatted(buf[i]))  
                .forEach(Console::write);  
        Console.write("%d:", buf[result - 1]);  
    }  
  
    private static void readFile(String path, int chunkSize)  
    {  
        try (FileInputStream fis = new FileInputStream(path)) {  
            byte [] buf = new byte[chunkSize];  
  
            IntStream.generate(() -> readByteCallback(fis, buf)).takeWhile(r -> r != -1).forEach(r -> processByteCallback(r, buf));  
            Console.writeLine();  
        }  
        catch (FileNotFoundException ignore) {  
            Console.Error.writeLine("Error occurred while opening file:%s", path);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
    }  
  
    public static void run(String[] args)  
    {  
        checkLengthEquals(2, args.length, "Wrong number of arguments");  
  
        try {  
            int chunkSize = Integer.parseInt(args[1]);  
  
            if (chunkSize <= 0)  
                throw new NumberFormatException();  
  
            readFile(args[0], chunkSize);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid chunk size");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
    }  
}
```

Stream API içerisinde bazı terminal işlemleri elde edilen stream'e ilişkin elemanlardan başka bir veri yapısı elde etmeye yöneliktir. Bu anlamda bir Stream'den bir dizi ya da bir collection gibi veri yapıları elde edilebilir. Şüphesiz bu durumda artık tutulan elemanlar da kopyalanmış olur. Bu işlemler dışında stream içerisinde elde edilen kaynağa ilişkin elemanların genel olarak kopyaları çıkartılmaz. Bu sebeple stream işlemleri oldukça efektif çalışma eğilimindedir.

Stream arayüzlerinin **toArray** metotları ile ilgili stream'e ilişkin elemanlardan bir dizi elde edilebilir. `IntStream, LongStream ve DoubleStream` sınıflarının `toArray` metotları birer tanedir ve parametresizdir. Bu metotlar sırasıyla int türden long türden ve double türden dizi referansına geri dönerler. 

Aşağıdaki örnekte durumu göstermek için dizi elde edilmiş ve sonrasında stdout'a yazdırılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Arrays;  
import java.util.Random;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            int count = Short.parseShort(args[0]);  
  
            if (count <= 0)  
                throw new NumberFormatException();  
  
            var random = new Random();  
  
            var primes = LongStream.generate(random::nextLong)  
                    .peek(v -> log.info("{}", v))  
                    .filter(NumberUtil::isPrime).limit(count).toArray();  
  
            Console.writeLine("Generated prime numbers:");  
            Arrays.stream(primes).forEach(Console::writeLine);
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid count value");  
        }  
    }  
}
```

`Stream` arayüzünün iki tane `toArray` metodu vardır. `Stream` arayüzünün parametresiz `toArray` metodu stream'e ilişkin elemanlardan oluşan `Object[]` referansına geri döner. İçsel olarak üretilen dizi genel olarak Stream'in açılımına yönelik  olmayacağından (yani örneğin `Stream<String>` ise `String[]` oluşturulmayabileceğinden) bu diziyi ilgili türden diziye cast işlemi `ClassCastException` oluşumuna yol açar. Bu durumda programcı ilgili dizinin elemanlarını dolaşırken her bir elemanı, dinamik türler homojense doğrudan cast işlemi ile, heterojense tür kontrolü yaparak ilgili türe cast işlemini yapmalıdır.

Aşağıdaki örnekte durumu göstermek için dizi elde edilmiş ve sonrasında stdout'a yazdırılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.NameFactory;  
  
import java.io.IOException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var names = NameFactory.loadFromTextFile(args[0]).NAMES;  
            var namesArray = names.stream()  
                    .filter(n -> n.contains(args[1]))  
                    .toArray();  
  
            Arrays.stream(namesArray)  
                    .map(o -> ((String)o).toUpperCase())  
                    .forEach(Console::writeLine);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte `ClassCastException` fırlatılır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.NameFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var names = NameFactory.loadFromTextFile(args[0]).NAMES;  
            var namesArray = names.stream()  
                    .filter(n -> n.contains(args[1]))  
                    .toArray();  
  
            String [] str = (String []) namesArray; //ClassCastException  
                        //...  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
    }  
}
```

`Stream<T>` arayüzünün `IntFunction<A[]>` parametreli `toArray` metodu parametresi ile aldığı callback'e ilişkin dizi elde edilmesini sağlar. Bu durumda `IntFunction<T>` için `apply` metodunun parametresi ilgili elemanın indeks numarasıdır. `apply` metodu `A[]` (yani generic dizi) türüne geri döner. Bu durumda `toArray` generic metodu da callback ile elde edilen dizi referansına geri döner.

Aşağıdaki örnekte durumu göstermek için dizi elde edilmiş ve sonrasında stdout'a yazdırılmıştır
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.NameFactory;  
  
import java.io.IOException;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var names = NameFactory.loadFromTextFile(args[0]).NAMES;  
            var namesArray = names.stream()  
                    .filter(s -> s.contains(args[1]))  
                    .toArray(String[]::new);  
  
            Arrays.stream(namesArray)  
                    .map(String::toUpperCase)  
                    .forEach(Console::writeLine);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.generator.ObjectArrayGenerator;  
  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var n = Integer.parseInt(args[0]);  
            var generator = new ObjectArrayGenerator();  
  
            Arrays.stream(generator.createObjectArray(n))  
                    .peek(o -> log.info("Dynamic type:{}, Value:{}", o.getClass().getSimpleName(), o))  
                    .filter(o -> o instanceof String)  
                    .map(o -> ((String)o).toUpperCase())  
                    .forEach(Console::writeLine);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid count value");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred:%s", e.getMessage());  
        }  
    }  
}
```

```java
package org.csystem.generator;  
  
import org.csystem.math.Complex;  
import org.csystem.math.geometry.AnalyticalCircle;  
import org.csystem.math.geometry.Circle;  
import org.csystem.math.geometry.Point;  
import org.csystem.util.string.StringUtil;  
  
import java.util.Random;  
import java.util.random.RandomGenerator;  
  
public class ObjectArrayGenerator {  
    private final RandomGenerator m_randomGenerator = new Random();  
  
  
    private Object createObject()  
    {  
        return switch (m_randomGenerator.nextInt(0, 10)) {  
            case 0 -> Point.createCartesian(m_randomGenerator.nextDouble(-100, 100), m_randomGenerator.nextDouble(-100, 100));  
            case 1 -> new Complex(m_randomGenerator.nextDouble(-10, 10), m_randomGenerator.nextDouble(-10, 10));  
            case 2 -> new Circle(m_randomGenerator.nextInt(0, 10));  
            case 3 -> new AnalyticalCircle(m_randomGenerator.nextInt(0, 10), m_randomGenerator.nextInt(-100, 100), m_randomGenerator.nextInt(-100, 100));  
            case 4 -> StringUtil.randomTextEN(m_randomGenerator, m_randomGenerator.nextInt(5, 16));  
            case 5 -> m_randomGenerator.nextInt(-128, 128);  
            case 6 -> (char)((m_randomGenerator.nextBoolean() ? 'A' : 'a') + m_randomGenerator.nextInt(26));  
            case 7 -> m_randomGenerator.nextDouble();  
            case 8 -> m_randomGenerator.nextBoolean();  
            default -> new Random();  
        };  
    }  
  
    public Object [] createObjectArray(int count)  
    {  
        Object [] objects = new Object[count];  
  
        for (int i = 0; i < count; ++i)  
            objects[i] = createObject();  
  
        return objects;  
    }  
}
```

Stream'ler verilerin organizasyonu bakımından iki gruba ayrılır: **ordered, unordered**. ordered bir stream ile ara bir işlem yapıldığında dizilim değişmez. unordered stream'lerde ara bir işlemde dizilimin aynı kalacağı garanti değildir. Stream elde edilen bazı kaynaklar kendileri dizilim anlamında ordered olduklarından elde edilen stream'ler de ordered olarak alınır. Örneğin `List`'den elde edilen bir stream ordered'dır ancak bir `HashSet`'den elde edilen stream ordered değil unordered'dır. Stream arayüzlerinin **unordered** metodu ile (aslında BaseStream arayüzünün metodudur) stream ordered veya unordered bakımdan nasıl olursa olsun unordered bir stream elde edilir.

Aşağıdaki örnekte elemanların öncelik sonralık ilişkisinin ara işlemler boyunca değişmeyeceği garanti altındadır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.Stream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        Stream.of(10, 20, 41, 8, 11, 6).filter(v -> v % 2 == 0).forEach(v -> Console.write("%d ", v));  
    }  
}
```

Aşağıdaki örnekte elemanların öncelik sonralık ilişkisinin ara işlemler boyunca değişmeyeceği garanti altında değildir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Set;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        Set.of(10, 20, 41, 8, 11, 6).stream().filter(v -> v % 2 == 0).forEach(v -> Console.write("%d ", v));  
    }  
}
```

Aşağıdaki örnekte elemanların öncelik sonralık ilişkisinin ara işlemler boyunca değişmeyeceği garanti altında değildir

```java
package org.csystem.app;
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.Stream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        Stream.of(10, 20, 41, 8, 11, 6).unordered().filter(v -> v % 2 == 0).forEach(v -> Console.write("%d ", v));  
    }  
}
```

Stream arayüzlerinin **distinct** metotları stream'e ilişkin elemanlardan tekrarlı olanlardan bir tane olacak şekilde stream elde edilmesini sağlar. `Stream` arayüzünün distinct metodu aynı olup olmama durumu için `equals` ve `hashCode` metotlarını kullanır. Bu metot sıralı stream'lerde (ordered stream) aynı olan elemanlardan stream içerisinde önce olanı alacağını garanti eder (stable), sıralı olmayan stream'ler (unordered stream) için bunu garanti etmez.

Aşağıdaki örneği inceleyiniz
```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.PRODUCTS.stream()  
                .distinct()  
                .forEach(p -> log.info("{}", p));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.getProductsAsSet().stream()  
                .distinct()  
                .forEach(p -> log.info("{}", p));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Stream arayüzlerinin **sorted** metotları, stream'e ilişkin elemanların doğal sıralanmış (natural sort order) stream'ini elde etmek için kullanılır. `Stream` arayüzünün parametresiz sorted metodu tipik olarak `Comparable` arayüzüne göre işlem yapar. Bu arayüzün `Comparator` parametreli metodu tipik olarak sıralama kriterini callback olarak alır.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.game.lottery.NumericLottery;  
  
import java.util.Arrays;  
import java.util.Random;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void writeNumbersCallback(int [] a)  
    {  
        Arrays.stream(a).forEach(v -> Console.write("%02d ", v));  
        Console.writeLine();  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            int n = Integer.parseInt(args[0]);  
            var lottery = new NumericLottery(new Random());  
  
            Arrays.stream(lottery.getNumbers(n)).forEach(Application::writeNumbersCallback);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid count value");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

```java
package org.csystem.game.lottery;  
  
import java.util.random.RandomGenerator;  
import java.util.stream.Stream;  
  
public class NumericLottery {  
    private final RandomGenerator m_randomGenerator;  
  
    public NumericLottery(RandomGenerator randomGenerator)  
    {  
        m_randomGenerator = randomGenerator;  
    }  
  
    public int [][] getNumbers(int n)  
    {  
        return Stream.generate(() -> m_randomGenerator.ints(1, 50).distinct().limit(6).sorted().toArray())  
                .limit(n).toArray(int[][]::new);  
    }  
}
```

Aşağıdaki örnekte ürünler içerisinde tekrarlananlardan birer tane alınmış ve `ProductInfo` sınıfının `compareTo` metoduna göre yani `Comparable` arayüzünü desteklemesine göre (price'a göre) artan sırada (ascending sort order) dizilmiştir. Bu sınıf bu arayüzü price değerlerinin karşılaştırılması biçiminde desteklemektedir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted()  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte ürünler içerisinde tekrarlananlardan birer tane alınmış ve price' a göre azalan sırada (descending sort order) dizilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted((p1, p2) -> p2.getPrice().compareTo(p1.getPrice()))  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örnek aşağıdaki gibi de yazılabilir. Çünkü ProductInfo Comparable arayüzünü price değerleri karşılaştırılacak şekilde desteklemektedir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.util.Comparator;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted(Comparator.reverseOrder())  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte ürünler içerisinde tekrarlananlardan birer tane alınmış ve stok miktarına göre artan sırada dizilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted((p1, p2) -> p1.getStock() - p2.getStock())  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örnek aşağıdaki gibi de yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
import java.util.Comparator;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted(Comparator.comparingInt(ProductInfo::getStock))  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte ürünler içerisinde tekrarlananlardan birer tane alınmış ve stok miktarına göre azalan sırada dizilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted((p1, p2) -> p2.getStock() - p1.getStock())  
                .forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte komut satırından alınan n değeri için n, a ve b değerleri için `[a, b]`aralığında rassal olarak n tane birbirinden farklı asal sayı artan sırada dizilmektedir. Şüphesiz n sayısı `[a, b]` aralığındaki birbirinden farklı asal sayıların sayısından büyükse sonsuz döngü oluşur

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
import java.util.stream.IntStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var n = Integer.parseInt(args[0]);  
            var a = Integer.parseInt(args[1]);  
            var b = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            IntStream.generate(() -> random.nextInt(a, b + 1))  
                    .filter(NumberUtil::isPrime)  
                    .distinct()  
                    .limit(n)  
                    .sorted()  
                    .forEach(v -> Console.write("%d ", v));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid value(s)");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örnek aşağıdaki gibi de yapılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var n = Integer.parseInt(args[0]);  
            var a = Integer.parseInt(args[1]);  
            var b = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            random.ints(a, b + 1)  
                    .filter(NumberUtil::isPrime)  
                    .distinct()  
                    .limit(n)  
                    .sorted()  
                    .forEach(v -> Console.write("%d ", v));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid value(s)");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


`Stream` arayüzünün **collect** metotları ile bir Stream'in elemanlarından oluşan bir veri yapısı ya da değer elde edilebilir. collect metotları`Collector<T, A, R>` isimli generic bir arayüz referansını parametre olarak alır. Bu arayüzün birinci generic tür parametresi girdiye ilişkin yani Stream'in açılımına ilişkin türdür. İkinci generic tür parametresi accumulator olarak kullanılır. İçsel bir parametredir. Genel olarak Stream'i kullananları ilgilendirmez. Yazanları ilgilendirir. Üçüncü generic parametresi ise elde edilecek sonucun türüdür. `Collector<T, A, R>` elde etmek için tipik olarak `Collectors` utility sınıfının metotları kullanılır. collect metoduna Collectors sınıfının metotları geçilerek ilgili sonuç elde edilir. Collectors sınıfının metotları, çok karşılaşılan işlemlere ilişkin metotlardır.

Collectors sınıfının **toList** metodu ilgili stream'den `List` elde etmek için kullanılır. Bu metottan elde edilen collection sınıfın immutable ya da mutable olup olmadığı garanti değildir. Genel olarak stream'e ilişkin kaynağa bağlıdır (implementation defined). Bu sebeple programcının, elde ettiği listede değişiklik yapması önerilmez.

Aşağıdaki örneği inceleyiniz. Örnek bazı static kod analizi araçlarında Java 17 sonrası için uyarı verebilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toList;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var products = productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted((p1, p2) -> p2.getStock() - p1.getStock())  
                .collect(toList());  
  
        products.forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`Java 10` ile birlikte `Collectors` sınıfına **toUnmodifiableList** isimli bir metot eklenmiştir. Bu metottan elde edilen collection sınıf immutable/unmodifiable özelliktedir. Metot, stream'e ilişkin bir eleman null ise `NullPointerException` fırlatır. Yani bu collection null referans kabul etmez, elde edilen collection sınıfta değişiklik yapılamaz.

Aşağıdaki örneği inceleyiniz. Örnek bazı static kod analizi araçlarında Java 17 sonrası için uyarı verebilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toUnmodifiableList;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var products = productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted((p1, p2) -> p2.getStock() - p1.getStock())  
                .collect(toUnmodifiableList());  
  
        products.forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`Java 16` ile birlikte `Stream` arayüzüne **toList**, default metot olarak eklenmiştir. Bu metot immutable/unmodifiable bir collection sınıfa geri döner. Bu metottan elde edilen `List` türünden referans ile listede değişiklik yapılması durumunda `UnsupportedOperationException` fırlatılır.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var products = productFactory.PRODUCTS.stream()  
                .distinct()  
                .sorted((p1, p2) -> p2.getStock() - p1.getStock())  
                .toList();  
  
        products.forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

**Anahtar Notlar:** Programcı `Java 17` ve sonrası ile çalışıyorsa `Stream` arayüzünün `toList` metodunu çağırmalıdır. Programcı elde edilen collection sınıfta değişiklik yapmak isterse bu durumda ilgili elemanları da içeren yeni bir collection sınıf yaratabilir.

`Collectors` sınıfının **toSet** metodu ilgili stream'den `Set` elde etmek için kullanılır. Bu metottan elde edilen collection sınıfın immutable ya da mutable olup olmadığı garanti değildir. Genel olarak stream'e ilişkin kaynağa bağlıdır (implementation defined). Bu sebeple programcının, elde ettiği listede değişiklik yapması önerilmez.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toSet;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var products = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(toSet());  
  
        products.forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`Java 10` ile birlikte `Collectors` sınıfına **toUnmodifiableSet** isimli bir metot eklenmiştir. Bu metottan elde edilen collection sınıf immutable/unmodifiable özelliktedir. Metot, stream'e ilişkin bir eleman null ise NullPointerException fırlatır. Yani bu collection null referans kabul etmez, elde edilen collection sınıfta değişiklik yapılamaz.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toUnmodifiableSet;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var products = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(toUnmodifiableSet());  
  
        products.forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Bu metotlar `mantıksal eşitlik (aynı olma)` kontrolü için `equals` ve `hashCode` metotlarını kullanırlar.

`Collectors` sınıfının **toMap** metotları tipik olarak `Map` elde etmek için kullanılabilir. Bu metottan elde edilen collection sınıfın immutable ya da mutable olup olmadığı garanti değildir. Genel olarak stream'e ilişkin kaynağa bağlıdır (implementation defined). Bu sebeple programcının, elde ettiği listede değişiklik yapması önerilmez. Bu metodun iki parametreli overload'u stream içerisinde aynı key olması durumunda `IllegalStateException` fırlatır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toMap;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var map = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(toMap(ProductInfo::getId, p -> p));  
  
        map.keySet().forEach(k -> Console.writeLine("%d -> %s", k, map.get(k)));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Bu metodun 3 parametreli overload'u indeks çakışması durumunda üçüncü parametresi ile aldığı BinaryOperator'e ilişkin callable'ın birinci parametresine argüman olarak ilgili indeksteki o anki değeri (value), ikinci argüman olarak karşılaşılan yeni değeri (tekrarlayan indeksteki) geçer. Bu durumda programcı çakışan indeks'lere ilişkin değerler için bir strateji belirlemiş olur.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toMap;  
  
@Slf4j  
class Application {  
    private static ProductInfo mergeFunctionCallback(ProductInfo currentProduct, ProductInfo newProduct)  
    {  
        currentProduct.setName("%s + %s ".formatted(currentProduct.getName(), newProduct.getName()));  
        currentProduct.setStock(currentProduct.getStock() + newProduct.getStock());  
        currentProduct.setCost(currentProduct.getCost().add(newProduct.getCost()));  
        currentProduct.setPrice(currentProduct.getCost().add(newProduct.getCost()));  
  
        return currentProduct;  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var map = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(toMap(ProductInfo::getId, p -> p, Application::mergeFunctionCallback));  
  
        map.keySet().forEach(k -> Console.writeLine("%d -> %s", k, map.get(k)));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Bu metodun 4 parametreli overload'unun dördüncü parametresi oluşturulacak Map'in türünü belirlemek için kullanılabilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
import java.util.TreeMap;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toMap;  
  
@Slf4j  
class Application {  
    private static ProductInfo mergeFunctionCallback(ProductInfo currentProduct, ProductInfo newProduct)  
    {  
        currentProduct.setName("%s + %s ".formatted(currentProduct.getName(), newProduct.getName()));  
        currentProduct.setStock(currentProduct.getStock() + newProduct.getStock());  
        currentProduct.setCost(currentProduct.getCost().add(newProduct.getCost()));  
        currentProduct.setPrice(currentProduct.getCost().add(newProduct.getCost()));  
  
        return currentProduct;  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var map = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(toMap(ProductInfo::getId, p -> p, Application::mergeFunctionCallback, TreeMap::new));  
  
        map.keySet().forEach(k -> Console.writeLine("%d -> %s", k, map.get(k)));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`Java 10` ile birlikte Collectors sınıfına **toUnmodifiableMap** metotları eklenmiştir. Bu metotlardan elde edilen collection sınıf immutable/unmodifiable özelliktedir. Metot, stream'e ilişkin bir eleman null ise `NullPointerException` fırlatır. Yani bu collection null referans kabul etmez, elde edilen collection sınıfta değişiklik yapılamaz. Bu metodun iki parametreli overload'u stream içerisinde aynı key olması durumunda `IllegalStateException` fırlatır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toUnmodifiableMap;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var map = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(toUnmodifiableMap(ProductInfo::getId, p -> p));  
  
        map.keySet().forEach(k -> Console.writeLine("%d -> %s", k, map.get(k)));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Bu metodun 3 parametreli overload'u indeks çakışması durumunda üçüncü parametresi ile aldığı BinaryOperator'e ilişkin callable'ın birinci parametresine argüman olarak ilgili indeksteki o anki değeri (value), ikinci argüman olarak karşılaşılan yeni değeri (tekrarlayan indeksteki) geçer. Bu durumda programcı çakışan indeks'lere ilişkin değerler için bir strateji belirlemiş olur.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.toUnmodifiableMap;  
  
@Slf4j  
class Application {  
    private static ProductInfo mergeFunctionCallback(ProductInfo currentProduct, ProductInfo newProduct)  
    {  
        currentProduct.setName("%s + %s ".formatted(currentProduct.getName(), newProduct.getName()));  
        currentProduct.setStock(currentProduct.getStock() + newProduct.getStock());  
        currentProduct.setCost(currentProduct.getCost().add(newProduct.getCost()));  
        currentProduct.setPrice(currentProduct.getCost().add(newProduct.getCost()));  
  
        return currentProduct;  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var map = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(toUnmodifiableMap(ProductInfo::getId, p -> p, Application::mergeFunctionCallback));  
  
        map.keySet().forEach(k -> Console.writeLine("%d -> %s", k, map.get(k)));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Bu metotlar anahtarların `mantıksal eşitlik (aynı olma)` kontrolü için `equals` ve `hashCode` metotlarını kullanırlar.

Stream arayüzünün **flatMap** metodu her bir elemanı bir stream'e dönüştürüp elde edilen tüm stream'lerin tek bir Stream olarak elde edilmesini sağlar (flatten). `map` metodu `1 - 1` dönüşüm yaparken `flatMap` metodu `1 - N` dönüşüm yaparak tek bir Stream elde edilmesini sağlar.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.TextFactory;  
  
import java.io.IOException;  
import java.nio.file.Path;  
import java.util.Arrays;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var count = Integer.parseInt(args[1]);  
  
            if (count < 1)  
                throw new NumberFormatException();  
  
            var textFactory = TextFactory.loadFromTextFile(Path.of(args[0]));  
  
            var opt = textFactory.LINES.stream()  
                    .limit(count)  
                    .flatMap(s -> Arrays.stream(s.split("[ ,.]")))  
                    .reduce("%s-%s"::formatted);  
  
            opt.ifPresentOrElse(Console::writeLine, () -> Console.writeLine("No any text!!"));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid count value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var count = Integer.parseInt(args[1]);  
  
            if (count < 1)  
                throw new NumberFormatException();  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var opt = factory.EMPLOYEES  
                    .stream()  
                    .limit(count)  
                    .flatMap(e -> e.getEmails().stream())  
                    .reduce("%s;%s"::formatted);  
  
            opt.ifPresentOrElse(Console::writeLine, () -> Console.writeLine("No such employee exists!"));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid count value!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Collectors sınıfının **toCollection** metodu ile bir stream'den istenilen türde bir collection elde edilebilir. Bu işlem için metot parametre olarak bir `Supplier` alır.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
import java.util.ArrayList;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var emails = factory.EMPLOYEES  
                    .stream()  
                    .flatMap(e -> e.getEmails().stream())  
                            .collect(Collectors.toCollection(ArrayList::new));  
  
            emails.forEach(Console::writeLine);  
        } 
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
import java.util.LinkedList;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var emails = factory.EMPLOYEES  
                    .stream()  
                    .flatMap(e -> e.getEmails().stream())  
                            .collect(Collectors.toCollection(LinkedList::new));  
  
            emails.forEach(Console::writeLine);  
        }
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
import java.util.HashSet;  
import java.util.LinkedList;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var emails = factory.EMPLOYEES  
                    .stream()  
                    .flatMap(e -> e.getEmails().stream())  
                            .collect(Collectors.toCollection(HashSet::new));  
  
            emails.forEach(Console::writeLine);  
        }
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


`IntStream`, `LongStream` ve `DoubleStream` arayüzlerinin **boxed** metotları ilgili stream'den `Stream` arayüzünün ilgili `sarmalayan sınıf (wrapper class)` açılımı türünden Stream referansına geri döner. Bu durumda kutulama işlemi, `mapToObj` metodu yerine `boxed` metodu kullanılarak yapılabilir/yapılmalıdır.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.numeric.NumberUtil;  
  
import java.util.Random;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var count = Integer.parseInt(args[0]);  
            var origin = Integer.parseInt(args[1]);  
            var bound = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            var primesList = random.ints(origin, bound)  
                    .filter(NumberUtil::isPrime)  
                    .limit(count)  
                    .boxed() //.mapToObj(p -> p)  
                    .toList();  
  
            primesList.forEach(p -> Console.write("%d ", p));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid count value!...");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`IntStream`, `DoubleStream` ve `LongStream` arayüzlerini **summaryStatistics** metotları sırasıyla **IntSummaryStatistics**, **DoubleSummaryStatistics** ve **LongSummaryStatistics** türünden referansa geri dönerler. Bu sınıfların **getAverage**, **getSum**, **getCount**, **getMin**, **getMax** gibi metotları ile stream'e ilişkin istatistiksel bilgiler elde edilebilir.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.stream.IntStream;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var statistics = IntStream.generate(() -> Console.readInt("Input a number:"))  
                .takeWhile(v -> v != 0)  
                .summaryStatistics();  
  
        Console.writeLine("Minimum:%d%nMaximum:%d%nAverage:%f%nCount:%d", statistics.getMin(), statistics.getMax(), statistics.getAverage(), statistics.getCount());  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.employee.Employee;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var statistics = factory.EMPLOYEES  
                    .stream()  
                    .mapToDouble(Employee::getAge)  
                    .summaryStatistics();  
  
            Console.writeLine("Minimum:%f%nMaximum:%f%nAverage:%f%nCount:%d", statistics.getMin(), statistics.getMax(), statistics.getAverage(), statistics.getCount());  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

[Çalışma sorusu](https://github.com/oguzkaran/Java-Sep-2024/blob/main/homework/Homework-004.pdf) Stream API kullanarak yazılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import java.util.stream.IntStream;  
  
@Slf4j  
class Application {  
    private static int continueOptionGeneratorCallback()  
    {  
        return IntStream.generate(() -> Console.readInt("Yeni bir değer girmek istiyor musunuz? [Evet için 1(bir) Hayır için 0(sıfır) değerlerinden birini giriniz]"))  
                .filter(o -> o ==  0 || o == 1)  
                .findFirst().orElse(0);  
    }  
  
    private static boolean notValidFlow()  
    {  
        Console.writeLine("Geçersiz değer girdiniz!...Yeni bir değer giriniz:");  
        return false;  
    }  
  
    private static boolean obtainValidValueCallback(int v)  
    {  
        return (0 <= v) && (v <= 100) || notValidFlow();  
    }  
  
    private static int obtainValueCallback()  
    {  
        return IntStream.generate(() -> Console.readInt("Bir tamsayı giriniz:")) 
                .filter(Application::obtainValidValueCallback)  
                .findFirst().orElse(0);  
    }  
  
    public static void run(String[] args)  
    {  
        var statistics = IntStream.generate(Application::continueOptionGeneratorCallback)  
                .takeWhile(o -> o == 1)  
                .map(ign -> obtainValueCallback())  
                .summaryStatistics();  
  
        var count = statistics.getCount();  
  
        Console.writeLine("Toplam %d değer girildi", count);  
        if (count > 0)  
            Console.writeLine("Max:%d%nMin:%d%nOrtalama:%.6f", statistics.getMax(), statistics.getMin(), statistics.getAverage());  
    }  
}
```

`Collectors` sınıfının **joining** metotları yazı birleştime işlemlerinde kullanılır. Parametresiz `joining` metodu stream'e ilişkin yazıları doğrudan birleştirir. 

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.employee.Employee;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var names = factory.EMPLOYEES.stream()  
                    .map(Employee::getName)  
                    .collect(Collectors.joining());  
  
            Console.writeLine(names);
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Metodun tek parametreli overload'u aldığı yazıyı ayraç olarak kullanıp birleştirme yapar. 

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.employee.Employee;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var names = factory.EMPLOYEES.stream()  
                    .map(Employee::getName)  
                    .collect(Collectors.joining(", "));  
  
            Console.writeLine(names);  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Metodun üç parametreli overload'u parametresi ile ayracı kullanarak, yine parametresi ile aldığı prefix ve suffix yazılarını sırasıyla yazının başına ve sonuna koyarak birleştirme yapar

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.employee.Employee;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var names = factory.EMPLOYEES.stream()  
                    .map(Employee::getName)  
                    .collect(Collectors.joining(", ", "[[ ", " ]]"));  
  
            Console.writeLine(names);  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`Collectors` sınıfının tek parametreli **partioningBy** metodu aldığı callback'e ilişkin koşula uyan elemanları elde edilen `Map<Boolean, List<T>>` veri yapısının true anahtarına karşılık gelen listeye, koşula uymayan elemanları ise elde edilen `Map<Boolean, List<T>>` veri yapısının false anahtarına karşılık gelen listeye ekler.

Aşağıdaki örnekte `50` sınır notuna göre geçenler ve kalanlar bölümlenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StudentFactory;  
import org.csystem.util.datasource.student.StudentInfo;  
  
import java.io.IOException;  
import java.nio.file.Path;  
import java.util.List;  
import java.util.Map;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
  
            var factory = StudentFactory.loadFromTextFile(Path.of(args[0]));  
  
            Map<Boolean, List<StudentInfo>> studentsMap = factory.STUDENTS.stream()  
                            .collect(Collectors.partitioningBy(s -> s.getMidtermGrade() * 0.4 + s.getFinalGrade() * 0.6 >= 50));  
  
            Console.writeLine("Success:");  
            studentsMap.get(true).forEach(Console::writeLine);  
  
            Console.writeLine();  
            Console.writeLine("Fail:");  
            studentsMap.get(false).forEach(Console::writeLine);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.PersonFactory;  
  
import java.io.IOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var age = Double.parseDouble(args[1]);  
  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
  
            var peopleMap = factory.PEOPLE.stream()  
                            .collect(Collectors.partitioningBy(p -> p.getAge() >= age));  
  
            Console.writeLine("People greater or equal than %f:", age);  
            peopleMap.get(true).forEach(Console::writeLine);  
  
            Console.writeLine();  
            Console.writeLine("People less than %f:", age);  
            peopleMap.get(false).forEach(Console::writeLine);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid age value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.employee.Employee;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
import java.time.LocalDate;  
import java.time.format.DateTimeFormatter;  
import java.time.format.DateTimeParseException;  
import java.util.List;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void employeeResulCallback(Boolean pred, List<Employee> employees)  
    {  
        var str = employees.stream()  
                .map(Employee::getName)  
                .collect(Collectors.joining(", "));  
  
        Console.writeLine("[%s] -> %s", pred ? "GE" : "S", str);  
        Console.writeLine("\n");  
    }  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var date = LocalDate.parse(args[1], DateTimeFormatter.ofPattern("dd-MM-yyyy"));  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var employeesMap = factory.EMPLOYEES.stream()  
                            .collect(Collectors.partitioningBy(e -> e.getBirthDate().isBefore(date)));  
  
            employeesMap.forEach(Application::employeeResulCallback);  
        }  
        catch (DateTimeParseException ignore) {  
            Console.Error.writeLine("Invalid date format. Date format must be like 06-09-2021");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte stokta bulunan ürünlerin satışı yapıldığında elde edilen kâr durumları, komut satırından alınan değere göre bölümlenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal threshold)  
    {  
        var productsMap = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(Collectors.partitioningBy(p -> p.getTotal().compareTo(threshold) >= 0));  
  
        Console.writeLine("Greater or equal than %s", threshold);  
        productsMap.get(true).forEach(Console::writeLine);  
  
        Console.writeLine("\n");  
  
        Console.writeLine("Less than %s", threshold);  
        productsMap.get(false).forEach(Console::writeLine);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var threshold = new BigDecimal(args[1]);  
  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, threshold),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid threshold value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stokta bulunan ürünlerin satışı yapıldığında elde edilen kâr durumlarına ilişkin kaçar tane olduğu bilgileri, komut satırından alınan değere göre bölümlenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal threshold)  
    {  
        var productsMap = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(Collectors.partitioningBy(p -> p.getTotal().compareTo(threshold) >= 0, Collectors.counting()));  
  
        productsMap.forEach((k, c) -> Console.writeLine("%s:%d", k ? "Greater or equal"  : "Less", c));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var threshold = new BigDecimal(args[1]);  
  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, threshold),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid threshold value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte komut satırından alınan n, a ve b int türden sayılarına göre `[a, b]` aralığında rassal olarak üretilen n tane sayı çift ve tek olmasına göre bölümlenmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var n = Integer.parseUnsignedInt(args[0]);  
            var a = Integer.parseInt(args[1]);  
            var b = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            var numbersMap = random.ints(a, b + 1)  
                    .limit(n)  
                    .peek(v -> log.info("{}", v))  
                    .boxed()  
                    .collect(Collectors.partitioningBy(v -> v % 2 == 0));  
  
            Console.writeLine("Evens:");  
            numbersMap.get(true).forEach(v -> Console.write("%d ", v));  
  
            Console.writeLine("\n");  
            Console.writeLine("Odds:");  
            numbersMap.get(false).forEach(v -> Console.write("%d ", v));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

`Collectors` sınıfının iki parametreli **partitioningBy** metodunda ikinci parametresi ile aldığı Collector arayüz parametresi ile bölümleme işleminde değerlere ilişkin elde edilen veri yapısı belirlenebilir

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 3, "Wrong number of arguments");  
            var n = Integer.parseUnsignedInt(args[0]);  
            var a = Integer.parseInt(args[1]);  
            var b = Integer.parseInt(args[2]);  
            var random = new Random();  
  
            var numbersMap = random.ints(a, b + 1)  
                    .limit(n)  
                    .peek(v -> log.info("{}", v))  
                    .boxed()  
                    .collect(Collectors.partitioningBy(v -> v % 2 == 0, Collectors.toUnmodifiableSet()));  
  
            Console.writeLine("Evens:");  
            numbersMap.get(true).forEach(v -> Console.write("%d ", v));  
  
            Console.writeLine("\n");  
            Console.writeLine("Odds:");  
            numbersMap.get(false).forEach(v -> Console.write("%d ", v));  
            Console.writeLine();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


`Collectors` sınıfının **groupingBy** metotları aldıkları callback'e göre sınıflandırma (gruplama) işlemi yaparlar. Metodun tek parametreli overload'u ile elde edilen `Map<K, List<T>>`  ile,  her bir anahtara (gruba) karşılık gelen elemanlar kullanılabilir.

Aşağıdaki örnekte kişiler medeni durumlarına göre gruplanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.PersonFactory;  
import org.csystem.util.datasource.people.Person;  
  
import java.io.IOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
            var peopleMap = factory.PEOPLE.stream().collect(Collectors.groupingBy(Person::getMaritalStatus));  
  
            peopleMap.forEach((ms, pl) -> pl.forEach(p -> Console.writeLine("%s->%s", p.getName(), ms)));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Metodun iki parametreli overload'u ile gruplanan bilgilere ilişkin collection belirlenebilir.

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.PersonFactory;  
import org.csystem.util.datasource.people.Person;  
  
import java.io.IOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
            var peopleMap = factory.PEOPLE.stream().collect(Collectors.groupingBy(Person::getMaritalStatus, Collectors.toUnmodifiableSet()));  
  
            peopleMap.forEach((ms, pl) -> pl.forEach(p -> Console.writeLine("%s->%s", p.getName(), ms)));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte kişiler medeni durumlarına göre kaçar kişi olduğu gruplanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.PersonFactory;  
import org.csystem.util.datasource.people.Person;  
  
import java.io.IOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
            var peopleMap = factory.PEOPLE.stream().collect(Collectors.groupingBy(Person::getMaritalStatus, Collectors.counting()));  
  
            peopleMap.forEach((ms, c) -> Console.writeLine("%s:%d", ms, c));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Metodun üç parametreli overload'un ikinci parametresi ile anahtara ilişkin veri yapısı call back olarak belirlenebilir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.PersonFactory;  
import org.csystem.util.datasource.people.Person;  
  
import java.io.IOException;  
import java.util.TreeMap;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
            var peopleMap = factory.PEOPLE.stream().collect(Collectors.groupingBy(Person::getMaritalStatus, TreeMap::new, Collectors.toUnmodifiableSet()));  
  
            peopleMap.forEach((ms, pl) -> pl.forEach(p -> Console.writeLine("%s->%s", p.getName(), ms)));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.PersonFactory;  
import org.csystem.util.datasource.people.MaritalStatus;  
import org.csystem.util.datasource.people.Person;  
  
import java.io.IOException;  
import java.util.Comparator;  
import java.util.TreeMap;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
            var peopleMap = factory.PEOPLE.stream().collect(Collectors.groupingBy(Person::getMaritalStatus,  
                    () -> new TreeMap<>(Comparator.comparing(MaritalStatus::toString)), Collectors.toUnmodifiableSet()));  
  
            peopleMap.forEach((ms, pl) -> pl.forEach(p -> Console.writeLine("%s->%s", p.getName(), ms)));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte çalışanlar izin günlerine göre gruplanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffInfo;  
  
import java.io.IOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffMap = factory.STAFF.stream()  
                            .collect(Collectors.groupingBy(StaffInfo::getRestDay));  
  
            staffMap.forEach((rd, sl) -> sl.forEach(s -> Console.writeLine("%s->%s", s.getName(), rd)));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte çalışanların izin günlerine göre kaçar kişi oldukları gruplanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffInfo;  
  
import java.io.IOException;  
import java.util.TreeMap;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var staffMap = factory.STAFF.stream()  
                            .collect(Collectors.groupingBy(StaffInfo::getRestDay, TreeMap::new, Collectors.counting()));  
  
            staffMap.forEach((rd, c) -> Console.writeLine("%s: %s", rd, c));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte `Mutlak Değerlendirme Tablosu` kullanılarak harf notlarına göre öğrenciler gruplanmıştır. 

Mutlak Değerlendirme Tablosu

| Puan Değerleri | Harfli Başarı Notu | Başarı Katsayısı |
| -------------- | ------------------ | ---------------- |
| 91-100         | AA                 | 4.00             |
| 82-90          | BA                 | 3.50             |
| 73-81          | BB                 | 3.00             |
| 64-72          | CB                 | 2.50             |
| 55-63          | CC                 | 2.00             |
| 50-54          | DC                 | 1.50             |
| 45-49          | DD                 | 1.00             |
| 0-44           | FF                 | 0.00             |

Geçme notu `midterm * 0.4 + final * 0.6` formülü ile hesaplanmıştır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StudentFactory;  
import org.csystem.util.datasource.student.Score;  
import org.csystem.util.datasource.student.StudentInfo;  
  
import java.io.IOException;  
import java.nio.file.Path;  
import java.util.TreeMap;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.groupingBy;  
import static java.util.stream.Collectors.toUnmodifiableList;  
  
@Slf4j  
class Application {  
    private static Score groupingByKeyCallback(StudentInfo studentInfo)  
    {  
        var grade = studentInfo.getMidtermGrade() * 0.4 + studentInfo.getFinalGrade() * 0.6;  
  
        return Score.findScoreByGrade(grade);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = StudentFactory.loadFromTextFile(Path.of(args[0]));  
            var studentMap = factory.STUDENTS.stream()  
                            .collect(groupingBy(Application::groupingByKeyCallback, TreeMap::new, toUnmodifiableList()));  
  
            studentMap.forEach((sc, sl) -> sl.forEach(s -> Console.writeLine("%s->%s", s, sc)));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte `Mutlak Değerlendirme Tablosu` kullanılarak harf notuna göre öğrenci sayıları gruplanmıştır

Mutlak Değerlendirme Tablosu

| Puan Değerleri | Harfli Başarı Notu | Başarı Katsayısı |
| -------------- | ------------------ | ---------------- |
| 91-100         | AA                 | 4.00             |
| 82-90          | BA                 | 3.50             |
| 73-81          | BB                 | 3.00             |
| 64-72          | CB                 | 2.50             |
| 55-63          | CC                 | 2.00             |
| 50-54          | DC                 | 1.50             |
| 45-49          | DD                 | 1.00             |
| 0-44           | FF                 | 0.00             |


Geçme notu `midterm * 0.4 + final * 0.6` formülü ile hesaplanmıştır.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StudentFactory;  
import org.csystem.util.datasource.student.Score;  
import org.csystem.util.datasource.student.StudentInfo;  
  
import java.io.IOException;  
import java.nio.file.Path;  
import java.util.TreeMap;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.counting;  
import static java.util.stream.Collectors.groupingBy;  
  
@Slf4j  
class Application {  
    private static Score groupingByKeyCallback(StudentInfo studentInfo)  
    {  
        var grade = studentInfo.getMidtermGrade() * 0.4 + studentInfo.getFinalGrade() * 0.6;  
  
        return Score.findScoreByGrade(grade);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = StudentFactory.loadFromTextFile(Path.of(args[0]));  
            var studentMap = factory.STUDENTS.stream()  
                            .collect(groupingBy(Application::groupingByKeyCallback, TreeMap::new, counting()));  
  
            studentMap.forEach((sc, c) -> Console.writeLine("%s: %s", sc, c));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Aşağıdaki örnekte `Mutlak Değerlendirme Tablosu` kullanılarak harf notuna göre başarılı öğrenci sayıları gruplanmıştır

Mutlak Değerlendirme Tablosu

| Puan Değerleri | Harfli Başarı Notu | Başarı Katsayısı |
| -------------- | ------------------ | ---------------- |
| 91-100         | AA                 | 4.00             |
| 82-90          | BA                 | 3.50             |
| 73-81          | BB                 | 3.00             |
| 64-72          | CB                 | 2.50             |
| 55-63          | CC                 | 2.00             |
| 50-54          | DC                 | 1.50             |
| 45-49          | DD                 | 1.00             |
| 0-44           | FF                 | 0.00             |

Geçme notu `midterm * 0.4 + final * 0.6` formülü ile hesaplanmıştır. Harf notu en az CC olan öğrenciler başarılı olabilmektedir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StudentFactory;  
import org.csystem.util.datasource.student.Score;  
import org.csystem.util.datasource.student.StudentInfo;  
  
import java.io.IOException;  
import java.nio.file.Path;  
import java.util.TreeMap;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.counting;  
import static java.util.stream.Collectors.groupingBy;  
  
@Slf4j  
class Application {  
    private static double calculateGrade(int midtermGrade, int finalGrade)  
    {  
        return midtermGrade * 0.4 + finalGrade * 0.6;  
    }  
  
    private static Score groupingByKeyCallback(StudentInfo studentInfo)  
    {  
        return Score.findScoreByGrade(calculateGrade(studentInfo.getMidtermGrade(), studentInfo.getFinalGrade()));  
    }  
  
    private static boolean filterSuccessCallback(StudentInfo studentInfo)  
    {  
        return Score.findScoreByGrade(calculateGrade(studentInfo.getMidtermGrade(),  
                studentInfo.getFinalGrade())).ordinal() <= Score.CC.ordinal();  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = StudentFactory.loadFromTextFile(Path.of(args[0]));  
            var studentMap = factory.STUDENTS.stream()  
                    .filter(Application::filterSuccessCallback)  
                    .collect(groupingBy(Application::groupingByKeyCallback, TreeMap::new, counting()));  
  
            studentMap.forEach((sc, c) -> Console.writeLine("%s: %s", sc, c));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Yukarıdaki örneklerde kullanılan Score enum sınıfının bir implementasyonu aşağıdaki gibidir. 

```java
package org.csystem.util.datasource.student;  
  
import java.util.Arrays;  
  
public enum Score {  
    AA(91, 100, 4.00),  
    BA(82, 90, 3.50),  
    BB(73, 81, 3.00),  
    CB(64, 72, 2.50),  
    CC(55, 63, 2.00),  
    DC(50, 54, 1.50),  
    DD(45, 49, 1.00),  
    FF(0, 44, 0.00);  
  
    public final int minGrade, maxGrade;  
    public final double successValue;  
  
    Score(int minGrade, int maxGrade, double successValue)  
    {  
        this.minGrade = minGrade;  
        this.maxGrade = maxGrade;  
        this.successValue = successValue;  
    }  
  
    public static Score findScoreByGrade(int grade)  
    {  
        if (grade < 0 || grade > 100)  
            throw new IllegalArgumentException("Grade must be between 0 and 100");  
  
        return Arrays.stream(values())  
                .filter(s -> s.minGrade <= grade)  
                .filter(s -> grade <= s.maxGrade)  
                .findFirst().orElse(FF);  
    }  
  
    public static Score findScoreByGrade(double grade)  
    {  
        if (grade < 0 || grade > 100)  
            throw new IllegalArgumentException("Grade must be between 0 and 100");  
  
        return findScoreByGrade((int)Math.round(grade));  
    }  
}
```

Aşağıdaki Score enum sınıfı, yukarıdakinden görece daha efektif yazılmıştır

```java
package org.csystem.util.datasource.student;  
  
import java.util.Arrays;  
import java.util.NavigableMap;  
import java.util.TreeMap;  
  
public enum Score {  
    AA(91, 100, 4.00),  
    BA(82, 90, 3.50),  
    BB(73, 81, 3.00),  
    CB(64, 72, 2.50),  
    CC(55, 63, 2.00),  
    DC(50, 54, 1.50),  
    DD(45, 49, 1.00),  
    FF(0, 44, 0.00);  
  
    private static final NavigableMap<Integer, Score> ms_map;  
  
    static {
        ms_map = new TreeMap<>();  
        Arrays.stream(values()).forEach(s -> ms_map.put(s.minGrade, s));  
    }  
  
    public final int minGrade, maxGrade;  
    public final double successValue;  
  
    Score(int minGrade, int maxGrade, double successValue)  
    {  
        this.minGrade = minGrade;  
        this.maxGrade = maxGrade;  
        this.successValue = successValue;  
    }  
  
    public static Score findScoreByGrade(int grade)  
    {  
        if (grade < 0 || grade > 100)  
            throw new IllegalArgumentException("Grade must be between 0 and 100");  
  
        return ms_map.get(ms_map.floorKey(grade));  
    }  
  
    public static Score findScoreByGrade(double grade)  
    {  
        if (grade < 0 || grade > 100)  
            throw new IllegalArgumentException("Grade must be between 0 and 100");  
  
        return findScoreByGrade((int)Math.round(grade));  
    }  
}
```

Buradaki Score enum sınıfında TreeMap elde edilmesi aşağıdaki gibi de yapılabilir. Score enum sınıfı açısından önemli olmasa da yukarıdaki elde etme biçiminin, bazı nesnelerin yaratılmasını engellendiğinden daha efektif olduğu söylenebilir

```java
package org.csystem.util.datasource.student;  
  
import java.util.Arrays;  
import java.util.NavigableMap;  
import java.util.TreeMap;  
import java.util.stream.Collectors;  
  
public enum Score {  
    AA(91, 100, 4.00),  
    BA(82, 90, 3.50),  
    BB(73, 81, 3.00),  
    CB(64, 72, 2.50),  
    CC(55, 63, 2.00),  
    DC(50, 54, 1.50),  
    DD(45, 49, 1.00),  
    FF(0, 44, 0.00);  
  
    private static final NavigableMap<Integer, Score> ms_map = new TreeMap<>();  
  
    static {  
        Arrays.stream(values()).forEach(s -> ms_map.put(s.minGrade, s));  
    }  
  
    public final int minGrade, maxGrade;  
    public final double successValue;  
  
    Score(int minGrade, int maxGrade, double successValue)  
    {  
        this.minGrade = minGrade;  
        this.maxGrade = maxGrade;  
        this.successValue = successValue;  
    }  
  
    public static Score findScoreByGrade(int grade)  
    {  
        if (grade < 0 || grade > 100)  
            throw new IllegalArgumentException("Grade must be between 0 and 100");  
  
        return ms_map.get(ms_map.floorKey(grade));  
    }  
  
    public static Score findScoreByGrade(double grade)  
    {  
        return findScoreByGrade((int)Math.round(grade));  
    }  
}
```

`Iterable` arayüzünden stream elde etmek için tipik olarak **StreamSupport** isimli utility sınıf kullanılır. Bu işlem için tipik olarak **Spliterator** parametreli **stream** metodu kullanılabilir. Metodun birinci parametresine `Iterable` arayüzünün **spliterator** metodundan elde edilen referans geçilebilir, metodun ikinci parametresi elde edilecek stream'in `parallel stream` olup olmamasına ilişkin flag parametresidir. StreamSupport sınıfının pek çok yararlı metodu vardır. `Spliterator`arayüzünün detaylarının şu aşamada önemi yoktur. `Iterable` arayüzünden stream elde edilmesi şu aşamada bir kalıp olarak düşünülebilir.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.PersonFactory;  
  
import java.io.IOException;  
import java.util.stream.Collectors;  
import java.util.stream.StreamSupport;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var age = Double.parseDouble(args[1]);  
  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
            var stream = StreamSupport.stream(factory.getPeopleAsIterable().spliterator(), false);  
            var peopleMap = stream.collect(Collectors.partitioningBy(p -> p.getAge() >= age));  
  
            Console.writeLine("People greater or equal than %f:", age);  
            peopleMap.get(true).forEach(Console::writeLine);  
  
            Console.writeLine();  
            Console.writeLine("People less than %f:", age);  
            peopleMap.get(false).forEach(Console::writeLine);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid age value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.collection.CollectionUtil;  
import org.csystem.util.datasource.factory.PersonFactory;  
  
import java.io.IOException;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var age = Double.parseDouble(args[1]);  
  
            var factory = PersonFactory.loadFromTextFile(args[0]);  
            var peopleMap = CollectionUtil.toStream(factory.getPeopleAsIterable())  
                    .collect(Collectors.partitioningBy(p -> p.getAge() >= age));  
  
            Console.writeLine("People greater or equal than %f:", age);  
            peopleMap.get(true).forEach(Console::writeLine);  
  
            Console.writeLine();  
            Console.writeLine("People less than %f:", age);  
            peopleMap.get(false).forEach(Console::writeLine);  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid age value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aslında `Stream` arayüzü **BaseStream** isimli bir arayüzden türetilmiştir. Bu arayüzün de çeşitli yararlı metotları bulunur. Arayüzün `iterator` metodu ile ilgili stream'den bir `Iterator` referansı elde edilebilir. Bu durumda bir stream'den bu metot kullanılarak `Iterable` referansı doğrudan elde edilebilir. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
import java.util.ArrayList;  
import java.util.stream.Collectors;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static <E> void print(Iterable<E> iterable)  
    {  
        iterable.forEach(Console::writeLine);  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal threshold)  
    {  
        var iterator = productFactory.PRODUCTS.stream()
		        .filter(p -> p.getTotal().compareTo(threshold) > 0) 
                .filter(p -> p.getStock() > 0)  
                .iterator();  
  
        print(() -> iterator);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var threshold = new BigDecimal(args[1]);  
  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, threshold),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid threshold value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static <E> void print(Iterable<E> iterable)  
    {  
        iterable.forEach(Console::writeLine);  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal threshold)  
    {  
        var stream = productFactory.PRODUCTS.stream()  
			    .filter(p -> p.getTotal().compareTo(threshold) > 0)
                .filter(p -> p.getStock() > 0);  
  
        print(stream::iterator);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var threshold = new BigDecimal(args[1]);  
  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, threshold),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid threshold value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static <E> void print(Iterable<E> iterable)  
    {  
        iterable.forEach(Console::writeLine);  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal threshold)  
    {  
        var products = productFactory.PRODUCTS;  
          
        print(products.stream().filter(p -> p.getStock() > 0).filter(p -> p.getTotal().compareTo(threshold) > 0)::iterator);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var threshold = new BigDecimal(args[1]);  
  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, threshold),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid threshold value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.collection.CollectionUtil;  
import org.csystem.util.datasource.factory.ProductFactory;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static <E> void print(Iterable<E> iterable)  
    {  
        iterable.forEach(Console::writeLine);  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory, BigDecimal threshold)  
    {  
        var products = productFactory.PRODUCTS;  
  
        print(CollectionUtil.toIterable(products.stream().filter(p -> p.getStock() > 0).filter(p -> p.getTotal().compareTo(threshold) > 0)));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var threshold = new BigDecimal(args[1]);  
  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(pf -> dataExistCallback(pf, threshold),  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid threshold value!...");  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

**Soru:** Bir dizinin (directory) içeriğini elde edip, bu bir nesne gibi sunan `DirectoryList` isimli iterable sınıfı aşağıdaki açıklamalara göre yazınız

**Açıklamalar:** 
- Sınıfın bildirimi aşağıdaki gibidir
```java
package org.csystem.io.file;  
  
import java.nio.file.Path;  
import java.util.Iterator;  
  
public class DirectoryList implements Iterable<Path> {  
    public DirectoryList(Path path)  
    {  
        throw new UnsupportedOperationException("TODO:");  
    }  
  
    public DirectoryList(String path)  
    {  
        throw new UnsupportedOperationException("TODO:");  
    }  
  
    @Override  
    public Iterator<Path> iterator()  
    {  
        throw new UnsupportedOperationException("TODO:");  
    }  
}
```
- Sınıfın public bölümünü değiştirmeden istediğiniz eklemeyi yapabilirsiniz.
- Sınıfı aşağıdaki tüm directory listesi elde etme yöntemleri ile ayrı ayrı yazınız:
	- `File` sınıfının `listFiles` metodu ile (Oğuz).
	- `Files` sınıfının `walk` metodu ile.
	- `Files` sınıfının `walkFileTree` metodu ile.


Collectors sınıfının **teeing** metodu bir stream için `aynı anda` iki farklı `Collector` ile işlem yapılmasını sağlar. Bu metot Java 12 ile eklenmiştir. Bu metot aldığı iki `Collector` referansına göre üçünü parametresi ile aldığı `BiFunction` callback'ini çağırır ve ilgili sonucu üretir. Bu metot ile ayrı ayrı elde edilmesi gereken sonuçlar birleştirilerek daha efektif şekilde hesaplanması sağlanır.

Aşağıdaki örnekte stokta bulunan ürünlerin totali ve sayısı hesaplanıp Bir String olarak elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
import java.math.BigDecimal;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.*;  
  
@Slf4j  
class Application {  
  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var result = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .map(ProductInfo::getTotal)  
                .collect(teeing(reducing(BigDecimal.ZERO, BigDecimal::add), counting(), "Total:%s, Count:%d"::formatted));  
  
        Console.writeLine(result);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte stokta bulunan ürünler arasında en yüksek total değerine sahip olan ile en düşük total değerine sahip olan bi DTO olarak elde edilmiştir 

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.EqualsAndHashCode;  
import lombok.Getter;  
import lombok.RequiredArgsConstructor;  
import lombok.experimental.Accessors;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.ProductFactory;  
import org.csystem.util.datasource.product.ProductInfo;  
  
import java.io.IOException;  
import java.util.Optional;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.*;  
  
@Slf4j  
class Application {  
    private static Optional<MinMaxProductDTO> mergerFunctionCallback(Optional<ProductInfo> pOpt1, Optional<ProductInfo> pOpt2)  
    {  
        return pOpt1.map(p -> new MinMaxProductDTO(p, pOpt2.orElse(null)));  
    }  
  
    private static void dataExistCallback(ProductFactory productFactory)  
    {  
        var opt = productFactory.PRODUCTS.stream()  
                .filter(p -> p.getStock() > 0)  
                .collect(teeing(maxBy(ProductInfo::compareTo), minBy(ProductInfo::compareTo),  
                        Application::mergerFunctionCallback));  
  
        opt.ifPresentOrElse(Console::writeLine, () -> Console.writeLine("No product found!"));  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            ProductFactory.loadFromTextFile(args[0])  
                    .ifPresentOrElse(Application::dataExistCallback,  
                            () -> Console.Error.writeLine("Data not exist!..."));  
        }  
  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
@Getter  
@RequiredArgsConstructor  
@Accessors(prefix = "m_")  
@EqualsAndHashCode  
class MinMaxProductDTO {  
    private final ProductInfo m_max;  
    private final ProductInfo m_min;  
  
    @Override  
    public String toString()  
    {  
        return "Min -> Name:%s, Total:%s%nMax -> Name:%s, Total:%s".formatted(m_min.getName(), m_min.getTotal(),  
                m_max.getName(), m_max.getTotal());  
    }  
}
```

Collectors sınıfının **collectingAndThen** metodu birinci parametresi ile aldığı `Collector` ile elde edilen verilerin ikinci parametresi ile aldığı callback ile dönüştürülmüş verilerin elde edilmesi için kullanılır. Bu metot Java 9 ile eklenmiştir. 

Aşağıdaki örnekte en yaşlı çalışan elde edilmiştir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffInfo;  
  
import java.io.IOException;  
import java.util.Comparator;  
import java.util.NoSuchElementException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.collectingAndThen;  
import static java.util.stream.Collectors.maxBy;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var oldestStaff = factory.STAFF.stream()  
                    .collect(collectingAndThen(maxBy(Comparator.comparingDouble(StaffInfo::getAge)),  
                            opt -> opt.orElseThrow(NoSuchElementException::new)));  
              
            Console.writeLine("Oldest staff:%s, Age:%f", oldestStaff, oldestStaff.getAge());  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (NoSuchElementException ignore) {  
            Console.Error.writeLine("No staff found!...");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Aşağıdaki örnekte çalışanların yaşları ortalaması int türüne yuvarlanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.factory.StaffFactory;  
import org.csystem.util.datasource.staff.StaffInfo;  
  
import java.io.IOException;  
import java.util.NoSuchElementException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.averagingDouble;  
import static java.util.stream.Collectors.collectingAndThen;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 1, "Wrong number of arguments");  
            var factory = StaffFactory.loadFromTextFile(args[0]);  
            var roundedAgeAverage = factory.STAFF.stream()  
                    .collect(collectingAndThen(averagingDouble(StaffInfo::getAge), Double::intValue));  
  
            Console.writeLine("Rounded age average:%d", roundedAgeAverage);  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred:%s", e.getMessage());  
        }  
        catch (NoSuchElementException ignore) {  
            Console.Error.writeLine("No staff found!...");  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Collectors sınıfının **flatMapping** metodu `flatMap` metodunun Collector ile çalışan versiyonudur. Bu metot da Java 9 ile eklenmiştir.

Aşağıdaki örnekte tüm çalışanlar medeni durumlarına göre gruplanmış ve her gruptaki çalışanların tüm email'ları aralarında noktalı virgül olacak şekilde birleştirilmiştir. Kısacası her bir medeni durum için tüm email'lar gruplanmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.datasource.employee.Employee;  
import org.csystem.util.datasource.factory.EmployeeFactory;  
  
import java.io.UncheckedIOException;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
import static java.util.stream.Collectors.*;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 2, "Wrong number of arguments");  
            var count = Integer.parseInt(args[1]);  
  
            if (count < 1)  
                throw new NumberFormatException();  
  
            var factory = EmployeeFactory.loadFromTextFile(args[0]);  
  
            var emailsMap = factory.EMPLOYEES.stream()  
                    .limit(count)  
                    .collect(groupingBy(Employee::getMaritalStatus, flatMapping(e -> e.getEmails().stream(), joining(";"))));  
  
            emailsMap.forEach((k, v) -> Console.writeLine("%s:%s", k, v));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid count value!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}
```
##### Birlikte Çalışan Kodlar

Birlikte çalışan kodları betimlemek için pek çok terim kullanılmaktadır. Bunların arasında bağlam (context) bakımından bazı farklılıklar bulunmaktadır. Bu terimlerin ve kavramların anlamları aşağıdaki gibi özetlenebilir:

**Concurrent Computing/Programming (Birden fazla akış ile çalışma):** Bu terim aslında en genel olanlardandır. Birden fazla akışın kullanılarak bir işin gerçekleştirilmesini anlatır. Örneğin, çok thread’li uygulamalar tipik olarak concurrent programming kavramı içerisinde değerlendirilebilir. Benzer biçimde parallel programlama da, dağıtık programlamlama da bir concurrent programming faaliyetidir.

**Distributed Computing/Programming (Dağıtık Programlama):** Bu terim ve anlattığı kavram işlerin birden fazla bilgisayara dağıtılarak birlikte gerçekleştirilmesi anlamına gelir. Terimin odaklandığı nokta söz konusu işlerin aynı makinede değil de bir ağdaki makinelerde koordineli olarak yürütülmesi sürecidir. Bugün dağıtık uygulamalar çok yaygınlaşmıştır. Şüphesiz dağıtık uygulamalar birtakım protokolleri kullanarak process'ler arası haberleşme yöntemleriyle koordinasyonu sağlamaktadır. Tipik olarak `IP protocol` ailesi tercih edilmektedir. Ancak dağıtık uygulamalar için daha yüksek seviyeli bir takım ortamlar (framework) ve kütüphaneler vardır. (Örneğin .NET’de WCF, Java’da RMI (Remote Method Invocation) vs.) Dağıtık uygulamalar ayrı bir kategori olduğundan burada ele alınmayacaktır.

**Multithreaded Computing/Programming (Çok thread'li programlama):** Bu terim aynı makinede işlerin birlikte birden fazla `thread` oluşturarak gerçekleştirilmesi anlamına gelir. Şüphesiz bu terim de aslında bir concurrent programming şemsiyesi altında düşünülebilir.

**Parallel Computing/Programming:** Bu terim bir işi aynı makinede thread’lere ayırarak ve onları farklı CPU ya da çekirdeklere atayarak (assign) `aynı anda` çalıştırma gayretini anlatmaktadır. Dolayısıyla burada toplamda hızlı bir işlemin yapılması hedeflenir. Şüphesiz tek CPU ya da tek çekirdekli sistemlerde parallel programlama yapılamaz. Öncelikle parallel programlama için söz konusu sistemde birden fazla CPU ve/veya çekirdek bulunması gerekir. Hatta parallel programlama faaliyetinde bir süredir grafik kartlarındaki işlemcilerden de faydalanılabilmektedir.
###### Process ve Thread Kavramları

Program terimi uygulamanın genel olarak çalışabilir veya çalıştırılabilir dosyasına verilen isimdir. İşletim sistemi düzeyinde çalışan programa **process** denir. Modern sistemlerde process'ler biraz ondan biraz bundan tekniğiyle çalıştırır. Process'lerin (aslında thread'lerin) işletim sistemi tarafından CPU ya da çekirdekler üzerinde çalıştırılmasına **çizelgeleme (scheduling)** denilmektedir. Thread aslında process'lerin ayrı akışlarını belirtir.

Tipik olarak işletim sistemi bir thread'i bir CPU ya da çekirdeğe atar (assign). O thread belirli bir süre çalıştırılır. Sonra işletim sistemi o thread'i durdurur (bloke eder/blocking). CPU ya da çekirdeğe diğer thread'i atar. Bir thread'in CPU ya da çekirdeğe atandığında parçalı çalışma süresine **quantum time** denir. Bu sürenin çok uzun olması interaktiviteyi azaltır (convoy effect). Bu sürenin çok kısa olması da birim zamanda yapılan işi (throughput) azaltır. Thread'ler arası geçiş (context switch) de maliyetli bir işlemdir. Bir process'in (aslında thread'in) state'leri aşağıdaki gibidir:

![ThreadStates](./media/ThreadStates.png)


Çok thread'li işletim sistemlerinde process çalışmaya bir thread ile başlar. Buna **main/primary thread** denir. Diğer thread'ler işletim sisteminin sistem fonksiyonları (örneğin Windows API fonksiyonları, Unix/Linux sistemlerinde POSIX fonksiyonları) kullanılarak yaratılır. 

Java'da thread işlemleri işletim sisteminden bağımsız olarak gerçekleştirilir. JavaSE'de thread işlemleri genel olarak aşağıdaki biçimlerde yapılabilmektedir:
- Thread sınıfından türetme yaparak.
- Runnable arayüzünü implemente ederek.
- Executor'lar kullanarak.
- Virtual Thread'ler ile (Java 21 ile eklendi)

Neden thread kullanalım? Bu sorunun cevabı domain'e göre değişiklik gösterebilse de genel olarak şu maddelerle özetlenebilir:
   - Thread'ler arka plan olayları izlemek için idealdir. Örneğin programcı hem bir işi yapıp hem de ekranın sağ üst köşesinde o anki tarih-zaman bilgisini saniyeler mertebesinde göstermek isteyebilir. Bu durumda pencerenin işlemleri devam ederken aynı zamanda başka bir thread de sistemden o anki tarih-zaman bilgisini alarak pencerenin sağ üst köşesinde gösterebilir. Bu durumda pencerenin ana akışı devam ederken tarih-zamana ilişkin işlemde asenkron olarak yapılmış olur. Bu anlamda thread'ler Graphical User Interface (GUI) uygulamalarında genel olarak gerekmektedir.

   - Thread'ler bir programı hızlandırmak için kullanılabilir. Programcı çok thread kullanarak daha fazla CPU zamanı elde edebilir.

   - Thread'ler blokeli IO işlemlerinde yoğun olarak kullanılmaktadır. Yani bir IO işlemi başlatıldığında belli bir süre bloke oluşabilir. Bu durumda diğer işlemlerin de yapılabilmesi için bloke akışın diğer akışlardan ayrılması yani başka bir thread'de yapılması gerekir.

   - Thread'ler paralel programlamada (parallel computig/programming) mecburen kullanılmaktadır.

JavaSE'de thread işlemlerine yönelik en temel sınıf **Thread** sınıfıdır. Thread sınıfının **start** metodu ile thread başlatılır (yaratılır). Programcı Thread sınıfından türetme yaparak **run** sanal metodunu override eder. run metodu yaratılan thread'e ilişkin akıştır.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.Random;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(int i, String pathBase, long count, int min, int max)  
    {  
        var tg = new TextGeneratorThread("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
  
        tg.start();  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(i, args[0], count, min, max));  
  
            Console.writeLine("run ends!...");
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGeneratorThread extends Thread {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGeneratorThread(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

**Anahtar Notlar:** Java'da thread'ler kategori olarak ikiye ayrılır: **Daemon, Non-daemon.** Bir thread default olarak bu özellikleri yaratıldığı thread'den alır. main thread non-daemon bir thread'dir.

Bir thread'i temsil eden Thread nesnesine ilişkin referans o thread içerisinde Thread sınıfının **currentThread** static metodu ile elde edilebilir. Thread sınıfının, thread'e özgü pek çok bilgisine yönelik metotları vardır. Örneğin **getName** metodu thread'in ismine geri döner. Her thread'in bir ismi vardır. Programcı bir isim vermese bile otomatik olarak isim verilir. main thread genel olarak `main` biçiminde isimlendirilir. Thread sınıfının **isDaemon** metodu thread'in deamon olup olmadığı bilgisini döndürür. 

Aşağıdaki örnekte main thread'in bazı bilgileri yazdırılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.Random;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(int i, String pathBase, long count, int min, int max)  
    {  
        var tg = new TextGeneratorThread("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
  
        tg.start();  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            var self = Thread.currentThread();  
  
            Console.writeLine("'%s' thread is %s", self.getName(), self.isDaemon() ? "daemon" : "non-daemon");  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(i, args[0], count, min, max));  
  
            Console.writeLine("run ends!...");  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGeneratorThread extends Thread {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGeneratorThread(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        Console.writeLine("'%s' thread is %s", getName(), isDaemon() ? "daemon" : "non-daemon");  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Bir thread başka bir thread yarattığında hangi thread'in önce çizelmeye gireceği o anki duruma bağlıdır. Yani hangisinin önce çizelgelemeye gireceği belirsizdir. (Hatta ayrı CPU ya da çekirdekte olurlarsa gerçekten aynı anda da çizelgelemeye girebilirler). Yukarıdaki örneği çeşitli değerler ile çalıştırarak sonuçları gözlemleyiniz. **Thread'lerin stack alanları birbirinden farklıdır ancak heap alanı ortaktır.** Dolayısıyla aynı nesne üzerinde birden fazla thread'in işlem yapması durumunda bir takım problemler (aslında dikkate alınması gereken durumlar) söz konusu olabilmektedir. Bu problemlere tipik olarak senkronizasyon problemleri denir. Senkronizasyon problemlerine ilişkin detaylar ileride ele alınacaktır. Yukarıdaki örnekte programcı tarafından yaratılan her bir thread'in `bw` referans değişkeni ayrı stack alanlarında yaratılır.

JavaSE'de Runnable arayüzünü implemente ederek de thread oluşturulabilir. Bu durumda Thread sınıfının Runnable parametreli ctor'ları kullanılır.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.Random;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(int i, String pathBase, long count, int min, int max)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var t = new Thread(tg);  
  
        t.start();  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            var self = Thread.currentThread();  
  
            Console.writeLine("'%s' thread is %s", self.getName(), self.isDaemon() ? "daemon" : "non-daemon");  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(i, args[0], count, min, max));  
  
            Console.writeLine("run ends!...");  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        var self = Thread.currentThread();  
        Console.writeLine("'%s' thread is %s", self.getName(), self.isDaemon() ? "daemon" : "non-daemon");  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Thread sınıfının **sleep** static metodu parametresi ile aldığı milisaniye değeri boyunca thread'i bloke eder. Bu metot belirli koşullar altında **InterruptedException** isimli checked bir exception fırlatır. 

Aşağıdaki örneği inceleyiniz. Şüphesiz aşağıdaki örnek Timer sınıfı (ya da benzeri) kullanılarak da yapılabilir. Örnek durumu göstermek için aşağıdaki gibi yazılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.time.LocalDateTime;  
import java.time.format.DateTimeFormatter;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");  
  
        try {  
            while (true) {  
                var now = LocalDateTime.now();  
  
                Console.write("\r%s", formatter.format(now));  
  
                Thread.sleep(1000);  
            }  
        }  
        catch (InterruptedException ignore) {  
            Console.Error.writeLine("Unreachable code for that special app!...");  
        }  
    }  
}
```

Benzer şekilde TimeUnit sınıfının **sleep** metodu da aldığı süre değeri boyunca thread'i bloke eder. Bu metot da belirli koşullar altında **InterruptedException** isimli checked bir exception fırlatır. 

Aşağıdaki örneği inceleyiniz. Şüphesiz aşağıdaki örnek Timer sınıfı (ya da benzeri) kullanılarak da yapılabilir. Örnek durumu göstermek için aşağıdaki gibi yazılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.time.LocalDateTime;  
import java.time.format.DateTimeFormatter;  
import java.util.concurrent.TimeUnit;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");  
  
        try {  
            while (true) {  
                var now = LocalDateTime.now();  
  
                Console.write("\r%s", formatter.format(now));  
  
                TimeUnit.SECONDS.sleep(1);  
            }  
        }  
        catch (InterruptedException ignore) {  
            Console.Error.writeLine("Unreachable code for that special app!...");  
        }  
    }  
}
```

InterruptedException'a ilişkin detaylar ileride ele alınacaktır. 

Bir thread non-daemon veya daemon olarak yaratılabilir. Bu özellik default olarak o thread'i yaratan thread'den alınır. Yani thread'i yaratan thread non-daemon ise thread non-daemon olur. main/primary thread non-daemon'dır. Non-daemon thread'lere **foreground thread**, daemon thread'lere ise **background thread** de denilmektedir. Thread'in daemon özelliği **setDaemon** metodu ile start edilmeden önce belirlenebilir. Bir thread'in daemon özelliği thread start edildikten sonra değiştirilmeye çalışılırsa exception oluşur.

**Non-daemon ve daemon thread'leri anlamak için en basit cümle şudur: Bir process içerisinde son non-daemon thread de sonlandığında tüm deamon thread'ler sonlanır**. Programcı bu basit cümleyi düşünerek bir thread'in daemon veya non-daemon olup olmayacağına domain'e göre karar verir.

Aşağıdaki örnekte main thread içerisinde yaratılan her thread daemon'dır. Örnekte main thread sonlandığında, process içerisinde hiç non-daemon thread kalmadığından diğer daemon thread'ler de sonlandırılır. Bu durumda process sonlanmış olur

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.Random;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(int i, String pathBase, long count, int min, int max)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var t = new Thread(tg);  
  
        t.setDaemon(true);  
        t.start();  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            var self = Thread.currentThread();  
  
            Console.writeLine("'%s' thread is %s", self.getName(), self.isDaemon() ? "daemon" : "non-daemon");  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(i, args[0], count, min, max));  
  
            Console.writeLine("run ends!...");  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        var self = Thread.currentThread();  
        Console.writeLine("'%s' thread is %s", self.getName(), self.isDaemon() ? "daemon" : "non-daemon");  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


Timer sınıfının ilgili ctor'u ile Timer'ın da daemon özelliği belirlenebilir.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.thread.ThreadUtil;  
  
import java.time.LocalDateTime;  
import java.time.format.DateTimeFormatter;  
import java.util.Timer;  
import java.util.TimerTask;  
  
@Slf4j  
class Application {  
  
    private static TimerTask clockTask()  
    {  
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");  
  
        return new TimerTask() {  
            @Override  
            public void run()  
            {  
                var now = LocalDateTime.now();  
  
                Console.write("\r%s", formatter.format(now));  
            }  
        };  
    }  
  
    public static void run(String[] args)  
    {  
        var timer = new Timer(true);  
  
        timer.scheduleAtFixedRate(clockTask(), 0, 1000);  
  
        ThreadUtil.sleep(5000);  
    }  
}
```

Thread'in daemon özelliğinin thread yaratıldıktan sonra değiştirilmesi durumunda exception oluşur. 

**Anahtar Notlar:** Bir exception fırlatılır ve yakalanmazsa, exception'ın fırlatıldığı thread abnormal bir biçimde sonlanır.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
import org.csystem.util.thread.ThreadUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.Random;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(int i, String pathBase, long count, int min, int max)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var t = new Thread(tg);
        
        t.start();  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            var self = Thread.currentThread();  
  
            Console.writeLine("'%s' thread is %s", self.getName(), self.isDaemon() ? "daemon" : "non-daemon");  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(i, args[0], count, min, max));  
  
            ThreadUtil.sleep(10000);  
  
            Console.writeLine("run ends!...");  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        var self = Thread.currentThread();  
  
        self.setDaemon(true);  
        Console.writeLine("'%s' thread is %s", self.getName(), self.isDaemon() ? "daemon" : "non-daemon");  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

Bir thread başka bir thread'i bekleyebilir. Bunun için thread sınıfının **join** metodu kullanılır. join metodunun parametresiz overload'u thread'in sonlanmasını bekler. Thread sonlandığında join çağrısı da bitmiş olur. 

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.ArrayList;  
import java.util.List;  
import java.util.Random;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(int i, String pathBase, long count, int min, int max, List<Thread> threads)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var t = new Thread(tg);  
  
        threads.add(t);  
    }  
  
    private static void joinThreadCallback(Thread thread)  
    {  
        try {  
            thread.join();  
        }  
        catch (InterruptedException ignore) {  
  
        }  
    }  
  
    private static void printLengthCallback(int i, String pathBase)  
    {  
        try {  
            var path = Path.of("%s-%d".formatted(pathBase, i + 1));  
              
            Console.writeLine("Size of %s:%d", path.getFileName(), Files.size(path));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while printing size:%s", e.getMessage());  
        }  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
            var threads = new ArrayList<Thread>();  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(i, args[0], count, min, max, threads));  
  
            threads.forEach(Thread::start);  
            threads.forEach(Application::joinThreadCallback);  
            IntStream.range(0, numberOfFiles).forEach(i -> printLengthCallback(i, args[0]));  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

join metodunun milisaniye parametreli overload'u en fazla bekleyeceği süreyi alır. Bu süre içerisinde thread sonlanırsa join çağrısı da sonlanır. Bu süre içerisinde beklenen thread sonlanmazsa join yine sonlanır. Bir thread'in yaşıyor (yani sonlanmadığı) olup olmadığı **isAlive** metodu ile elde edilebilir. Bu durumda, süreli join metotları ile bekleme durumunda beklemenin süre dolmasından mı yoksa beklenen thread'in sonlanmasından dolayı mı tamamlandığı bilgisi tipik olarak isAlive metodu ile kontrol edilebilir.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.ArrayList;  
import java.util.List;  
import java.util.Random;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(int i, String pathBase, long count, int min, int max, List<Thread> threads)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var t = new Thread(tg, "thread-%d".formatted(i + 1));  
  
        threads.add(t);  
    }  
  
    private static void joinThreadCallback(Thread thread, long duration, String pathBase)  
    {  
        try {
            thread.join(duration);  
            if (!thread.isAlive()) {  
                var name = thread.getName();  
                var path = Path.of("%s-%s".formatted(pathBase, name.substring(name.lastIndexOf('-') + 1)));  
  
                Console.writeLine("Size of %s:%d", path.getFileName(), Files.size(path));  
            }  
            else  
                Console.writeLine("%s not completed yet", thread.getName());  
        }  
        catch (InterruptedException ignore) {  
  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while printing size:%s", e.getMessage());  
        }  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 6, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
            var threads = new ArrayList<Thread>();  
            var duration = Long.parseLong(args[5]);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(i, args[0], count, min, max, threads));  
  
            threads.forEach(Thread::start);  
            threads.forEach(t -> new Thread(() -> joinThreadCallback(t, duration,  args[0])).start());  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

**Anahtar Notlar:** Yukarıdaki örnekte `thread.join(duration)` çağrısı süreden dolayı sonlanmışsa`thread.isAlive()` çağrısına gelene kadar ilgili thread sonlanmış olabilir. Bu durum aralık çok çok küçük de olsa gerçekleşebilir (race condition). Pek çok örnekte (burada da) önemli bir durum değildir.

**Sınıf Çalışması:** Klavyeden `b` girildiğinde `saat:dakika:saniye` biçiminde bir sayaç başlatan ve `e` girildiğinde sayacı durduran uygulamayı yazınız. Program `q` girildiğinde sonlanacaktır. Bu karakterler dışında değer girilmesi durumunda hiç bir şey yapılmayacaktır. Sayaç çalışıyorken  tekrar `b` basılırsa herhangi bir şey yapılmayacaktır. Sayaç her 'b' işleminde kaldığı yerden devam edecektir.

**Anahtar Notlar:** Thread'ler algoritmik olarak iki gruba ayrılabilir: **I/O bound thread, CPU bound thread.** Bir thread zamanının çoğunu CPU'yu meşgul ederek yani pek bloke duruma gelmeden geçiriyorsa bu tip thread'lere `CPU bound thread` denir. Tersine bir thread zamanının çoğunu bloke olarak geçiriyorsa bu thread'lere `I/O bound thread` denir. Şüphesiz bu göreceli bir kavramdır. Hiç birisine girmeyen ya da her ikisi de girebilecek thread'ler de olabilir.

Bir thread aşağıdaki durumlardan biri gerçekleştiğinde sonlanır:
- Thread akışına ilişkin metodun sonlanması durumunda sonlanır. Şüphesiz en normal durum budur.
- Thread daemon bir thread ise, thread'in ait olduğu process içerisindeki tüm non-daemon thread'ler sonlandığında sonlanır.
- Process sonlandırıldığında sonlanır. Örneğin, Java için`System.exit` metodu herhangi bir noktada çağrıldığında process sonlanacağı için tüm thread'ler de sonlanır.
- Thread içerisinde bir exception oluşursa ve yakalanamazsa ilgili thread sonlanır.

**Dikkat edilirse bir thread'i doğrudan sonlandırmaya ilişkin bir metot yoktur.** Aslında Thread sınıfının stop isimli bir metodu başlangıçta bu iş tasarlanmıştı. Ancak bir thread'i doğrudan sonlandırmanın kritik işlemlerde çeşitli problemlere yol açabileceği dolayısıyla bu metot deprecated (for removal) yapıldı. Hatta bir çok sistemde şu anda çalışmamaktadır. Peki programcı bir thread'i başka bir thread içerisinden sonlandırmayı nasıl yapacaktır? Aslında sonlandırma işlemi doğrudan değil, mantıksal olarak yapılabilir. Yani, genel olarak bir thread, diğer thread'in normal sonlanması için gereken koşulları hazırlar. Bu durumda ilk akla gelen bir flag değerinin diğer thread'den değiştirilerek ilgili thread'in bu flag değerine göre sonlandırılmasını sağlamak biçiminde olabilir. 

Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
  
        new Thread(worker::demoWorkerThread).start();  
        new Thread(worker::demoStopperThread).start();  
    }  
}  
  
  
class DemoWorker {  
    private boolean m_stopFlag;  
  
    public void demoStopperThread()  
    {  
        Console.readLine();  
        m_stopFlag = true;  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;
  
        while (!m_stopFlag) {  
            ++sum;  
        }  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
    }  
}
```

Bu yöntemin üç tane tipik problemi olabilir: 
- Derleyiciler genel olarak optimizasyonlarını uygulamanın multi threaded olabileceğine yönelik yapmazlar. Sanki uygulama single threaded bir uygulamaymış gibi yaparlar. Bu durumda bir değişkenin değerinin değişmediği ama kullanıldığı bir akış için, değere daha hızlı erişilebildiğinden register'larda saklayabilirler. Bu durumda o değişkenin değeri başka bir thread'de değiştirildiğinde diğer thread'de değişiklik fark edilemez. Bunun için derleyiciye ilgili `değişkenin değerini hep bellekten kullan` anlamına gelen **volatile** anahtar sözcüğü ile bildirim yapılabilir. Bu durumda derleyici `genel olarak` buradaki optimizasyonu yapmayabilir:

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
  
        new Thread(worker::demoWorkerThread).start();  
        new Thread(worker::demoStopperThread).start();  
    }  
}  
  
  
class DemoWorker {  
    private volatile boolean m_stopFlag;  
  
    public void demoStopperThread()  
    {  
        Console.readLine();  
        m_stopFlag = true;  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;
  
        while (!m_stopFlag) {  
            ++sum;  
        }  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
    }  
}
```
- flag değerinin değiştirilmesi birden fazla makine komutu ile yapıldığında değiştirildiği anda hemen diğer akış tarafından görülemeyebilir. Bu durumda bu işlemin **atomic** bir biçimde yapılması gerekir.
- İlgili thread, örneğin `join` yada `sleep` gibi thread'i bloke eden bir metot içerisindeyse bu durumda bloke olduğu sürece flag değerinin değiştiğini anlayamaz.

Aslında bir thread'in **interrupt flag** denilen bir flag değeri vardır ve bu flag değeri thread başlatıldığında **mantıksal false** değerinde yani **reset** durumundadır. Thread sınıfının **interrupt** metodu interrupt flag değerini **set** duruma getirir yani **mantıksal true** değerine çeker. Bu işlem atomic bir biçimde yapılır. Yani bu `set veya reset` işlemi bitene kadar o flag değerine yönelik araya hiç bir işlem giremez. `sleep, join` gibi **thread'e özgü, thread'i bloke eden metotlar bloke durumdayken** interrupt flag değeri set edilirse veya interrupt flag değeri set edilmişken bu metotlara akış girerse, `InterruptedException` fırlatırlar ve **interrupt flag değerini reset ederler.** Ayrıca Thread sınıfının static **interrupted** ve non-static **isInterrupted** isimli iki metodu ile interrupt flag değerinin set edilip edilmediği test edilebilir. Bu iki metodun static ve non-static olmaları dışında farkı ileride ele alınacaktır.

Bu durumda yukarıdaki demo örneğin aşağıdakiler gibi yapılması iyi bir tekniktir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;  
  
        while (!Thread.interrupted())  
            ++sum;  
          
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
    }  
}
```

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;  
  
        while (!Thread.currentThread().isInterrupted())   
            ++sum;  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
    }  
}
```

Aşağıdaki demo örnekte sleep metodu InterruptedException fırlattığından döngüden çıkılmıştır. Örnekte, sleep metodu interrupt flag değerini reset ettiği için akış ikinci döngüye de girecektir

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;  
  
        try {  
            while (true) {  
                ++sum;  
                Thread.sleep(500);  
            }  
        }  
        catch (InterruptedException e) {  
            Console.writeLine("\nWorker thread ends!sum:%d", sum);  
        }  
        while (!Thread.interrupted())  
            ++sum;  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
    }  
}
```


Aşağıdaki demo örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.thread.ThreadUtil;  
  
import java.util.Random;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
        var waitingResultThread = new Thread(() -> worker.demoWaitingResultThread(workerThread));  
  
        waitingResultThread.start();  
  
        new Thread(() -> worker.demoWaitingStopperThread(waitingResultThread)).start();  
    }  
}  
  
class DemoWorker {  
    private long m_sum;  
  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWaitingStopperThread(Thread waitingThread)  
    {  
        ThreadUtil.sleep(5000);  
        waitingThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        try {  
            while (true) {  
                ++m_sum;  
                Thread.sleep(500);  
            }  
        }  
        catch (InterruptedException e) {  
            Console.writeLine("\nWorker thread ends!");  
        }  
    }  
  
    public void demoWaitingResultThread(Thread workerThread)  
    {  
        try {  
            workerThread.join();  
            Console.writeLine("\nNormal Termination -> sum:%d", m_sum);  
        }  
        catch (InterruptedException e) {  
            Console.writeLine("\nInterrupted -> sum:%d", m_sum);  
        }  
    }  
}
```

Thread sınıfının `isInterrupted` metodu interrupt flag değeri set durumdayken (yani true döndüğünde), interrupt flag değerini reset etmez.

Aşağıdaki demo örnekte thread interrupt edildikten sonra ikinci döngüye girmez

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;  
  
        while (!Thread.currentThread().isInterrupted())  
            ++sum;  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
  
        while (!Thread.currentThread().isInterrupted())  
            ++sum;  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
    }  
}
```

Thread sınıfının `interrupted` metodu interrupt flag değeri set durumdayken (yani true döndüğünde), interrupt flag değerini reset eder.

Aşağıdaki demo örnekte thread interrupt edildikten sonra ikinci döngüye girmez

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;  
  
        while (!Thread.interrupted())  
            ++sum;  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
  
        while (!Thread.currentThread().isInterrupted())  
            ++sum;  
  
        Console.writeLine("\nWorker thread ends!sum:%d", sum);  
    }  
}
```


**Anahtar Notlar:** sleep, join, interrupted, isInterrupted gibi interrupt flag değerine bakan metotlara `thread cancellation point` de denilmektedir. `thread cancellation point` aslında Unix/Linux dünyasına özgü bir terimdir. Java'da da benzer şekilde çalıştığından son yıllarda bu terim kullanılmaktadır.

Aşağıdaki demo örnekte demoWorkerThread metoduna ilişkin thread diğer thread tarafından sonlandırılamaz. Örnek özelinde thread'in sonlanabilmesi için tek koşul process'in sonlanmasıdır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    private long m_sum;  
  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        while (true)  
            ++m_sum;  
    }  
}
```

Aşağıdaki demo örnekte demoWorkerThread metoduna ilişkin thread, demoStopperThread metoduna ilişkin thread sonlandığında sonlanır. Çünkü, daemon olarak yaratılmıştır

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.setDaemon(true);  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    private long m_sum;  
  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
        Console.writeLine("sum:%d", m_sum);  
        Console.readLine();  
        workerThread.interrupt();  
        Console.writeLine("sum:%d", m_sum);  
    }  
  
    public void demoWorkerThread()  
    {  
        while (true)  
            ++m_sum;  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz ve yorumlayınız

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;  
  
        try {  
            while (!Thread.interrupted()) {  
                ++sum;  
                Thread.sleep(5);  
            }  
        }  
        catch (InterruptedException ignore) {  
            Console.writeLine("\nWorker thread ends-1!sum:%d", sum);  
        }  
  
        while (!Thread.currentThread().isInterrupted())  
            ++sum;  
  
        Console.writeLine("\nWorker thread ends-2!sum:%d", sum);  
    }  
}
```

Aşağıdaki demo örneği inceleyiniz ve yorumlayınız

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
  
@Slf4j  
class Application {  
    public static void run(String[] args)  
    {  
        var worker = new DemoWorker();  
        var workerThread = new Thread(worker::demoWorkerThread);  
  
        workerThread.start();  
        new Thread(() -> worker.demoStopperThread(workerThread)).start();  
    }  
}  
  
class DemoWorker {  
    public void demoStopperThread(Thread workerThread)  
    {  
        Console.readLine();  
        workerThread.interrupt();  
        Console.readLine();  
        workerThread.interrupt();  
    }  
  
    public void demoWorkerThread()  
    {  
        long sum = 0;  
  
        try {  
            while (!Thread.currentThread().isInterrupted()) {  
                ++sum;  
                Thread.sleep(5);  
            }  
        }  
        catch (InterruptedException ignore) {  
            Console.writeLine("\nWorker thread ends-1!sum:%d", sum);  
        }  
  
        while (!Thread.interrupted())  
            ++sum;  
  
        Console.writeLine("\nWorker thread ends-2!sum:%d", sum);  
    }  
}
```

Bir thread'in kendi akışı içerisinde `interrupt` metodunu çağırması `(Thread.currentThread().interrupt() çağrısı)` anlamlı mıdır? Şüphesiz bir thread'in sonlandırmak ya da akışı yönetmek anlamında başka bir thread gibi interrupt flag değerini set etmesi anlamsızdır. Bu durum çoğu zaman (hatta neredeyse her zaman), akış içerisinde interrupt flag değerinin set durumuna bakan ve InterruptedException fırlatmasıyla birlikte interrupt flag değerini reset eden metotlar (sleep, join vb.) için interrupt flag değerinin set durumda bırakılması istendiğinde kullanılır. Tipik kullanıma ilişkin yapay (pseudo) kod örneği şu şekildedir:

```java
try {
	while (true) {
		//...
		<interrupt flag değerine bakan metot çağrısı> 
		//...
	}
}
catch (InterruptedException e) {
	//...
	Thread.currentThread().interrupt(); //**
}
```

Burada `**` ile belirtilen koddan sonra thread içerisinde interrupt flag değeri set durumunda olacaktır.
###### Executors

Thread yaratılması işletim sistemi düzeyinde bir takım alt seviye işlemlerin yapılmasına yol açmaktadır. Bazı uygulamalarda çok fazla thread'in beraber yaratılması gerekebilmektedir. Örneğin multi-client bir server herhangi bir client'ın işlemi devam ederken başka bir client gelmesi durumunda da hizmet verebilmesi için her client'ın bağlantısından sonra o client için bir thread açmalıdır. İşte böyle bir durumda çok fazla client'ın bağlantı yapmaya çalışması, thread yaratılırken aşağı seviyeli işlemler dolayısıyla belirli bir yavaşlığa sebep olabilir. İşte böyle durumlarda bu maliyet için işletim sistemlerinin bazı yöntemleri bulunur. Bu yöntemler işletim sistemlerine göre değişiklik gösterebilmektedir. İşte Java 5 ile bu gibi durumlara yönelik işlemleri yapan sınıfları ve metotları içeren **executors** eklenmiştir. Executors ile tipik olarak **thread havuzları (thread pools)** oluşturulabilmektedir. Thread havuzları ile önceden yaratılmış thread'ler gerektiğinde start edilebilmektedir. Yani yukarıda anlatılan thread yaratma maliyeti daha işin başında yapılmaktadır. Bu durumda aşağı seviyeli (süphesiz yüksek seviyeli de) thread yaratma maliyeti minimalize edilmiş olur. Şüphesiz executors bu işlemi en nihayetinde işletim sisteminin sağladığı yöntemler ile yapmaktadır. Bu yöntemler Java programcısını doğrudan ilgilendirmemektedir. **Java programcısı açısından çoğu durumda klasik thread yerine executors kullanımı tercih edilmelidir.** O zaman Thread sınıfına neden ihtiyaç vardır? Thread sınıfının çeşitli metotları thread havuzlarında da kullanılabilmektedir. Şüphesiz thread havuzlarından alınan thread'ler de Java anlamında birer Thread'dir. Kısaca programcı açısından thread havuzları da arka planda Thread sınıfını kullanıyor olarak düşünülebilir. Executors çok geniş bir kütüphanedir ve pek çok işleme yönelik metotları ve sınıfları vardır. **Bir thread havuzu da ayrı bir thread'dir.**

Executors ile `thread havuzu` oluşturmak için `Executors` sınıfının çeşitli static (factory) metotları kullanılabilmektedir. Burada ele alacağımız metotları şunlardır:

**newSingleThreadExecutor:** Bu metot ile havuzda tek bir thread yaratılmış olur ve gerektiğinde kullanılabilir. Bu durumda yalnızca bir tane thread başlatılabilir. İkinci bir thread'in başlatılması durumunda diğer thread'in bitmesi beklenir. Yani havuzda aynı anda çalıştırılacak thread sayısı bir tanedir.

**newFixedThreadPool:** Bu metot ile havuzda `n` tane thread yaratılmış olur. Burada n tane thread running durumundayken n + 1 ve yukarısındaki thread'ler başlatıldığında havuzdaki diğer thread'lerin bitmesi beklenir. Yani havuzda aynı anda çalıştırılacak thread sayısı n tanedir. Bu metodun bu n sayısını parametre olarak alan overload'u vardır.

**newCachedThreadPool:** Bu metot ile teorik olarak thread havuzundan istenildiği kadar thread kullanılabilmektedir. Bu işlemi etkin bir şekilde yapacağını garanti eder. Şüphesiz, aynı anda yaratılmış thread sayısının işletim sistemi düzeyinde bir limiti vardır.

Bu metotlar **ExecutorService** arayüz referansına geri dönerler. Bu üç metodun da kullanımına programcı senaryosuna göre karar verir. Eğer tek bir thread sürekli kullanılacaksa bu durumda `newFixedThreadPool(1)` çağrısı yerine `newSingleThreadExecutor()` çağrısı yapılması tavsiye edilir. Aslında thread havuzu da bir thread yardımıyla yönetilir. Genel olarak thread havuzu ile işlemler bittiğinde thread havuzuna ilişkin thread'in de sonlandırılması gerekir. Bu da ExecutorService arayüzünün **shutdown** metodu ile yapılabilir. shutdown metodu da asenkron olarak çalışır yani metot thread havuzu sonlanmadan sonlanır. Çağrıldığında eğer **execute/submit** edilmiş thread'ler varsa thread havuzu bu thread'ler sonlanıncaya kadar yok edilmez ancak yeni bir thread execute/submit edilemez. ExecutorService ile bir thread start etmek için tipik olarak iki tane metot kullanılır: **execute, submit**. Bu metotlar aldıkları callback'ler ile thread'in başlamasını tetiklerler. Yani metotlar aldıkları calback'leri havuzdan aldıkları thread akışı içerisinde çalıştırırlar.

execute metodunun geri dönüş değeri yoktur. Metot, callback olarak `Runnable` alır. Metodun geri dönüş değeri olmaması dolayısıyla tipik olarak bir thread'in başlatılıp işlemine devam etmesi ve o thread'le ilgili başka bir thread'de işlem yapılmamaması durumunda kullanılır (run & forget).

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.Random;  
import java.util.concurrent.ExecutorService;  
import java.util.concurrent.Executors;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(ExecutorService threadPool, int i, String pathBase, long count, int min, int max)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
  
        threadPool.execute(tg);  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
  
            var executorService = Executors.newFixedThreadPool(numberOfFiles);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(executorService, i, args[0], count, min, max));  
  
            executorService.shutdown();  
  
            Console.writeLine("run ends!...");  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```


submit metodunun geri dönüş değeri `Future<?>` arayüzü türündendir. Bu arayüz submit edilen thread'i temsil eder. `Future` arayüzünün **get** metotları ile thread beklenebilir. Bu metodun parametresiz overload'u ilgili thread'in bitmesine kadar çağrıldığı akışı bloke eder.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.ArrayList;  
import java.util.List;  
import java.util.Random;  
import java.util.concurrent.ExecutionException;  
import java.util.concurrent.ExecutorService;  
import java.util.concurrent.Executors;  
import java.util.concurrent.Future;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static void createThreadCallback(ExecutorService threadPool, int i, String pathBase, long count, int min, int max, List<Future<?>> threads)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var future = threadPool.submit(tg);  
  
        threads.add(future);  
    }  
  
    private static void getFutureCallback(Future<?> future)  
    {  
        try {  
            future.get();  
        }  
        catch (InterruptedException | ExecutionException ignore) {  
  
        }  
    }  
  
    private static void printLengthCallback(int i, String pathBase)  
    {  
        try {  
            var path = Path.of("%s-%d".formatted(pathBase, i + 1));  
  
            Console.writeLine("Size of %s:%d", path.getFileName(), Files.size(path));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO error occurred while printing size:%s", e.getMessage());  
        }  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 5, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
            var futures = new ArrayList<Future<?>>();  
            var executorService = Executors.newFixedThreadPool(numberOfFiles);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(executorService, i, args[0], count, min, max, futures));  
  
            futures.forEach(Application::getFutureCallback);  
            executorService.shutdown();
            IntStream.range(0, numberOfFiles).forEach(i -> printLengthCallback(i, args[0]));  
            
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    @Override  
    public void run()  
    {  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

get metodunun iki parametreli overload'unun birinci parametresi ilgili thread'in bekleneceği maksimum süreyi (timeout) alır, ikinci parametresi ise birinci parametrede geçilen değerin biriminin belirlendiği TimeUnit türündendir.

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.ArrayList;  
import java.util.List;  
import java.util.Random;  
import java.util.concurrent.*;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static class FutureInfo {  
        final TextGenerator textGenerator;  
        final Future<?> future;  
  
        public FutureInfo(TextGenerator textGenerator, Future<?> future)  
        {  
            this.textGenerator = textGenerator;  
            this.future = future;  
        }  
    }  
    private static void createThreadCallback(ExecutorService threadPool, int i, String pathBase, long count, int min, int max, List<FutureInfo> threads)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var future = threadPool.submit(tg);  
  
        threads.add(new FutureInfo(tg, future));  
    }  
  
    private static void getFutureCallback(FutureInfo futureInfo, long duration)  
    {  
        var pathStr = futureInfo.textGenerator.getPath();  
  
        try {  
            futureInfo.future.get(duration, TimeUnit.MILLISECONDS);  
            var path = Path.of(pathStr);  
  
            Console.writeLine("Size of %s:%d", path.getFileName(), Files.size(path));  
        }  
        catch (TimeoutException ignore) {  
            Console.writeLine("Text generation for %s not completed yet", pathStr);  
        }  
        catch (InterruptedException | ExecutionException | IOException ignore) {  
  
        }  
    }
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 6, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
            var duration = Long.parseLong(args[5]);  
            var futures = new ArrayList<FutureInfo>();  
            var executorService = Executors.newCachedThreadPool(); //Executors.newFixedThreadPool(numberOfFiles * 2);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(executorService, i, args[0], count, min, max, futures));  
  
            futures.forEach(fi -> executorService.execute(() -> getFutureCallback(fi, duration)));  
            executorService.shutdown();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final String m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = path;  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    public String getPath()  
    {  
        return m_path;  
    }  
  
    @Override  
    public void run()  
    {  
        try (var bw = Files.newBufferedWriter(Path.of(m_path), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
        }  
        catch (IOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }  
    }  
}
```

submit metodunun iki parametreli overload'u birinci parametresi ile thread'e ilişkin callback'i Runnable olarak alır. İkinci parametresine geçilen referansa ilişkin türden açılımlı Future arayüz referansına geri döner. Yani, `Future<T>` türüne geri döner. Bu metot ile tipik olarak ikinci parametresi ile geçilen referans thread bitiminde elde edilir. Yani programcı geçtiği referansı callback içerisinde kullanarak thread bitiminde bir sonuç olarak elde eder.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.ArrayList;  
import java.util.List;  
import java.util.Random;  
import java.util.concurrent.*;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static class FutureInfo {  
        final TextGenerator textGenerator;  
        final Future<TextGenerator.FileInfo> future;  
  
        public FutureInfo(TextGenerator textGenerator, Future<TextGenerator.FileInfo> future)  
        {  
            this.textGenerator = textGenerator;  
            this.future = future;  
        }  
    }  
  
    private static void createThreadCallback(ExecutorService threadPool, int i, String pathBase, long count, int min, int max, List<FutureInfo> threads)  
    {  
        var fileInfo = new TextGenerator.FileInfo();  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max, fileInfo);  
        var future = threadPool.submit(tg, fileInfo);  
  
        threads.add(new FutureInfo(tg, future));  
    }  
  
    private static void getFutureCallback(FutureInfo futureInfo, long duration)  
    {  
        try {  
            var fileInfo = futureInfo.future.get(duration, TimeUnit.MILLISECONDS);  
  
            if (!fileInfo.path.toString().isEmpty())  
                Console.writeLine("Size of %s:%d in thread %s", fileInfo.path, fileInfo.size, fileInfo.threadName);  
            else  
                Console.writeLine("Exception occurred in thread %s", fileInfo.threadName);  
        }  
        catch (TimeoutException ignore) {  
            Console.writeLine("Text generation for %s not completed yet in thread", futureInfo.textGenerator.getPath());  
        }  
        catch (InterruptedException | ExecutionException ignore) {  
  
        }  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 6, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
            var duration = Long.parseLong(args[5]);  
            var futures = new ArrayList<FutureInfo>();  
            var executorService = Executors.newFixedThreadPool(numberOfFiles * 2);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(executorService, i, args[0], count, min, max, futures));  
  
            futures.forEach(fi -> executorService.execute(() -> getFutureCallback(fi, duration)));  
            executorService.shutdown();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Runnable {  
    private final Path m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
    private final FileInfo m_fileInfo;  
  
    public static class FileInfo {  
        public Path path;  
        public long size;  
        public String threadName;  
    }  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max, FileInfo fileInfo)  
    {  
        m_path = Path.of(path);  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
        m_fileInfo = fileInfo;  
    }  
  
    public Path getPath()  
    {  
        return m_path;  
    }  
  
    @Override  
    public void run()  
    {  
        m_fileInfo.threadName = Thread.currentThread().getName();  
        try (var bw = Files.newBufferedWriter(m_path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
  
            m_fileInfo.path = m_path;  
            m_fileInfo.size = Files.size(m_path);  
        }  
        catch (IOException e) {  
            m_fileInfo.path = Path.of("");  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
    }  
}
```

submit metodunun `Callable<T>` parmetreli overload'u kullanılarak thread'den sonuç elde edilebilir.

Aşağıdaki örneği inceleyiniz

```java
package org.csystem.app;  
  
import com.karandev.io.util.console.Console;  
import lombok.extern.slf4j.Slf4j;  
import org.csystem.util.string.StringUtil;  
  
import java.io.BufferedWriter;  
import java.io.IOException;  
import java.io.UncheckedIOException;  
import java.nio.file.Files;  
import java.nio.file.Path;  
import java.nio.file.StandardOpenOption;  
import java.util.ArrayList;  
import java.util.List;  
import java.util.Optional;  
import java.util.Random;  
import java.util.concurrent.*;  
import java.util.random.RandomGenerator;  
import java.util.stream.IntStream;  
import java.util.stream.LongStream;  
  
import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;  
  
@Slf4j  
class Application {  
    private static class FutureInfo {  
        final TextGenerator textGenerator;  
        final Future<Optional<TextGenerator.FileInfo>> future;  
  
        public FutureInfo(TextGenerator textGenerator, Future<Optional<TextGenerator.FileInfo>> future)  
        {  
            this.textGenerator = textGenerator;  
            this.future = future;  
        }  
    }  
  
    private static void createThreadCallback(ExecutorService threadPool, int i, String pathBase, long count, int min, int max, List<FutureInfo> threads)  
    {  
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);  
        var future = threadPool.submit(tg);  
  
        threads.add(new FutureInfo(tg, future));  
    }  
  
    private static void getFutureCallback(FutureInfo futureInfo, long duration)  
    {  
        try {  
            var fileInfoOpt = futureInfo.future.get(duration, TimeUnit.MILLISECONDS);  
  
            fileInfoOpt.ifPresentOrElse(fi -> Console.writeLine("Size of %s:%d", fi.path, fi.size),  
                    () -> Console.writeLine("Exception occurred in current thread!"));  
        }  
        catch (TimeoutException ignore) {  
            Console.writeLine("Text generation for %s not completed yet", futureInfo.textGenerator.getPath());  
        }  
        catch (InterruptedException | ExecutionException ignore) {  
  
        }  
    }  
  
    public static void run(String[] args)  
    {  
        try {  
            checkLengthEquals(args.length, 6, "Wrong number of arguments");  
            var numberOfFiles = Integer.parseInt(args[1]);  
            var count = Long.parseLong(args[2]);  
            var min = Integer.parseInt(args[3]);  
            var max = Integer.parseInt(args[4]);  
            var duration = Long.parseLong(args[5]);  
            var futures = new ArrayList<FutureInfo>();  
            var executorService = Executors.newFixedThreadPool(numberOfFiles * 2);  
  
            IntStream.range(0, numberOfFiles)  
                    .forEach(i -> createThreadCallback(executorService, i, args[0], count, min, max, futures));  
  
            futures.forEach(fi -> executorService.execute(() -> getFutureCallback(fi, duration)));  
            executorService.shutdown();  
        }  
        catch (NumberFormatException ignore) {  
            Console.Error.writeLine("Invalid values!...");  
        }  
        catch (UncheckedIOException e) {  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
        catch (Exception e) {  
            Console.Error.writeLine("Error occurred :%s", e.getMessage());  
        }  
    }  
}  
  
class TextGenerator implements Callable<Optional<TextGenerator.FileInfo>> {  
    private final Path m_path;  
    private final RandomGenerator m_randomGenerator;  
    private final long m_count;  
    private final int m_min;  
    private final int m_max;  
  
    public static class FileInfo {  
        public Path path;  
        public long size;  
  
        public FileInfo(Path path, long size)  
        {  
            this.path = path;  
            this.size = size;  
        }  
    }  
  
    private void generateCallback(BufferedWriter bw)  
    {  
        try {  
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));  
        }  
        catch (IOException e) {  
            throw new UncheckedIOException(e);  
        }  
    }  
  
    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)  
    {  
        m_path = Path.of(path);  
        m_randomGenerator = randomGenerator;  
        m_count = count;  
        m_min = min;  
        m_max = max;  
    }  
  
    public Path getPath()  
    {  
        return m_path;  
    }  
  
    @Override  
    public Optional<FileInfo> call()  
    {  
        Optional<TextGenerator.FileInfo> fileInfoOpt;  
  
        try (var bw = Files.newBufferedWriter(m_path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {  
            LongStream.rangeClosed(0, m_count)  
                    .forEach(i -> generateCallback(bw));  
  
            fileInfoOpt = Optional.of(new FileInfo(m_path, Files.size(m_path)));  
        }  
        catch (IOException e) {  
            fileInfoOpt = Optional.empty();  
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());  
        }  
  
        return fileInfoOpt;  
    }  
}
```

