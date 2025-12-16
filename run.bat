set projectLocation=D:\Eclipse\eclipse\framework_batch62
cd %projectLocation%
set classpath=%projectLocation%\bin;%projectLocation%\lib\*
java org.testng.TestNG %projectLocation%\testng.xml