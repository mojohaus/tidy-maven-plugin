def log = new File(basedir, 'build.log').text
assert log.contains('The POM violates the code style. Please format it by running `mvn tidy:pom`.')
