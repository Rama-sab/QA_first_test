
package main.najah.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
//import org.junit.platform.suite.api.IncludePackages;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;


@Suite
@SelectClasses({
	CalculatorTest.class,
	ProductTest.class,
    UserServiceSimpleTest.class,
    RecipeBookTest.class
})
//@IncludePackages("main.najah.test")
public class AllTestsSuite {
    


}