package br.com.erudio.rest_with_spring_boot_and_java_erudio.math;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

public class SimpleMath {
    public Double sum(
             Double numberOne,
             Double numberTwo
    ) {
        return numberOne + numberTwo;
    }

    public Double sub(
            Double numberOne,
            Double numberTwo
    ) {
        return numberOne - numberTwo;
    }

    public Double mul(
            Double numberOne,
            Double numberTwo
    ) {
        return numberOne * numberTwo;
    }

    public Double div(
            Double numberOne,
            Double numberTwo
    ) {
        return numberOne / numberTwo;
    }

    public Double mean(
            Double numberOne,
            Double numberTwo
    ) {
        return (numberOne + numberTwo) / 2;
    }


    public Double sqrt(
            Double number
    ) {
        return Math.sqrt(number);
    }
}
