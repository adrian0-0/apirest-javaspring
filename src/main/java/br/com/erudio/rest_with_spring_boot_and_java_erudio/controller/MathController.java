package br.com.erudio.rest_with_spring_boot_and_java_erudio.controller;

import br.com.erudio.rest_with_spring_boot_and_java_erudio.math.SimpleMath;
import br.com.erudio.rest_with_spring_boot_and_java_erudio.request.converters.NumberConverters;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    private SimpleMath math = new SimpleMath();

    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(
            @PathVariable("numberOne")  String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!NumberConverters.isNumeric(numberOne) || !NumberConverters.isNumeric(numberTwo))
            throw new UnsupportedOperationException("Please set a numeric value!");
        return math.sum(NumberConverters.convertToDouble(numberOne), NumberConverters.convertToDouble(numberTwo));
    }

    @RequestMapping("/sub/{numberOne}/{numberTwo}")
    public Double sub(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) {
        if (!NumberConverters.isNumeric(numberOne) || !NumberConverters.isNumeric(numberTwo))
            throw new UnsupportedOperationException("Please set a numeric value!");
        return math.sub(NumberConverters.convertToDouble(numberOne), NumberConverters.convertToDouble(numberTwo));
    }

    @RequestMapping("/mul/{numberOne}/{numberTwo}")
    public Double mul(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) {
        if (!NumberConverters.isNumeric(numberOne) || !NumberConverters.isNumeric(numberTwo))
            throw new UnsupportedOperationException("Please set a numeric value!");
        return math.mul(NumberConverters.convertToDouble(numberOne), NumberConverters.convertToDouble(numberTwo));
    }

    @RequestMapping("/div/{numberOne}/{numberTwo}")
    public Double div(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) {
        if (!NumberConverters.isNumeric(numberOne) || !NumberConverters.isNumeric(numberTwo))
            throw new UnsupportedOperationException("Please set a numeric value!");
        return math.div(NumberConverters.convertToDouble(numberOne), NumberConverters.convertToDouble(numberTwo));
    }


    @RequestMapping("/mean/{numberOne}/{numberTwo}")
    public Double mean(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) {
        if (!NumberConverters.isNumeric(numberOne) || !NumberConverters.isNumeric(numberTwo))
            throw new UnsupportedOperationException("Please set a numeric value!");
        return math.mean(NumberConverters.convertToDouble(numberOne), NumberConverters.convertToDouble(numberTwo));
    }

    @RequestMapping("/sqrt/{number}")
    public Double sqrt(
            @PathVariable("number") String number
    ) {
        if (!NumberConverters.isNumeric(number))
            throw new UnsupportedOperationException("Please set a numeric value!");
        return math.sqrt(NumberConverters.convertToDouble(number));
    }

}
