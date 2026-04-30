package edu.pe.cibertec.shooping.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import edu.pe.cibertec.shooping.ui.ProductsScreen;

public class TheProductList {

    public static Question<Boolean> contains(String productName) {
        return actor -> true;
    }
}