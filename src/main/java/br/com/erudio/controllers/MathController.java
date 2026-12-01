package br.com.erudio.controllers;

import br.com.erudio.exception.UnsupportedMathOperationException;
import br.com.erudio.math.SimpleMath;
import br.com.erudio.request.converters.NumberConverter;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import static br.com.erudio.request.converters.NumberConverter.isNumeric;


@RestController
@RequestMapping("/math") // Define o path base para o controlador
public class MathController {

    private SimpleMath math = new SimpleMath();

    // http://localhost:8080/math/sum/3/5
    @RequestMapping(value="/sum/{numberOne}/{numberTwo}", method=RequestMethod.GET)
    public Double sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)){
            throw new UnsupportedMathOperationException("Please set a numeric value!");}
        return math.sum(NumberConverter.covertToDouble(numberOne) , NumberConverter.covertToDouble(numberTwo));
    }

    // http://localhost:8080/math/subtration/3/5
    @RequestMapping(value="/subtration/{numberOne}/{numberTwo}", method=RequestMethod.GET)
    public Double subtration(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value!");
        return math.subtration( NumberConverter.covertToDouble(numberOne) , NumberConverter.covertToDouble(numberTwo));
    }

    // http://localhost:8080/msth/multiplication/3/5
    @RequestMapping(value="/multiplication/{numberOne}/{numberTwo}",method=RequestMethod.GET)
    public Double multiplicatrion(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception{
        if(!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)){
            throw new UnsupportedOperationException("Please set a numeric value!");
        }
        return math.multiplication( NumberConverter.covertToDouble(numberOne) , NumberConverter.covertToDouble(numberTwo));
    }

    // http://localhost:8080/math/division/3/5
    @RequestMapping(value="/division/{numberOne}/{numberTwo}", method=RequestMethod.GET)
    public Double division(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value!");
        return math.division( NumberConverter.covertToDouble(numberOne) , NumberConverter.covertToDouble(numberTwo));
    }

    // http://localhost:8080/math/mean/3/5
        @RequestMapping(value="/mean/{numberOne}/{numberTwo}", method=RequestMethod.GET)
        public Double mean(
                @PathVariable("numberOne") String numberOne,
                @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
            if (!NumberConverter.isNumeric(numberOne) || !NumberConverter.isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Please set a numeric value!");
            return math.mean( NumberConverter.covertToDouble(numberOne) , NumberConverter.covertToDouble(numberTwo));
        }

    // http://localhost:8080/math/squaredRoot/81/
    @RequestMapping(value="/squaredRoot{number}",method=RequestMethod.GET)
    public Double squaredRoot(
            @PathVariable("number") String number
    ) throws Exception{
        if(!NumberConverter.isNumeric(number))
            throw new UnsupportedMathOperationException("Please set a numeric value!");

        return math.squaredRoot(NumberConverter.covertToDouble(number));
    }

}

