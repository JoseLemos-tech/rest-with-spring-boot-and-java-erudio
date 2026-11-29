package br.com.erudio.controllers;

import br.com.erudio.exception.UnsupportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/math") // Define o path base para o controlador
public class MathController {

    // http://localhost:8080/math/sum/3/5
    @RequestMapping(value="/sum/{numberOne}/{numberTwo}", method=RequestMethod.GET)
    public Double sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)){
            throw new UnsupportedMathOperationException("Please set a numeric value!");}
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }

    // http://localhost:8080/math/subtration/3/5
    @RequestMapping(value="/subtration/{numberOne}/{numberTwo}", method=RequestMethod.GET)
    public Double subtration(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value!");
        return convertToDouble(numberOne) - convertToDouble(numberTwo);
    }

    // http://localhost:8080/msth/multiplication/3/5
    @RequestMapping(value="/multiplication/{numberOne}/{numberTwo",method=RequestMethod.GET)
    public Double multiplicatrion(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception{
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)){
            throw new UnsupportedOperationException("Please set a numeric value!");
        }
        return convertToDouble(numberOne) * convertToDouble(numberTwo);
    }

    // http://localhost:8080/math/division/3/5
    @RequestMapping(value="/division/{numberOne}/{numberTwo}", method=RequestMethod.GET)
    public Double division(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo))
            throw new UnsupportedMathOperationException("Please set a numeric value!");
        return convertToDouble(numberOne) / convertToDouble(numberTwo);
    }

    // http://localhost:8080/math/mean/3/5
        @RequestMapping(value="/mean/{numberOne}/{numberTwo}", method=RequestMethod.GET)
        public Double mean(
                @PathVariable("numberOne") String numberOne,
                @PathVariable("numberTwo") String numberTwo
    ) throws Exception {
            if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Please set a numeric value!");
            return (convertToDouble(numberOne) + convertToDouble(numberTwo)) / 2;
        }

    // http://localhost:8080/math/squaredRoot/81/
    @RequestMapping(value="/squaredRoot{number}",method=RequestMethod.GET)
    public Double squaredRoot(
            @PathVariable("numberOne") String number
    ) throws Exception{
        if(!isNumeric(number)) throw new UnsupportedMathOperationException("Please set a numeric value!");

        Double value = convertToDouble(number);
        if (value > 0) throw new UnsupportedMathOperationException("Please set a numeric value!");
        return Math.sqrt(value);
    }

    private Double convertToDouble(String strNumber) throws IllegalArgumentException {

        if (strNumber == null || strNumber.isEmpty())
            throw new UnsupportedMathOperationException("Please set a numeric value!");
        String number = strNumber.replace(",", "."); //R$ 5,00 USD 5.00
        return Double.parseDouble(number);
    }

    private boolean isNumeric(String strNumber) {
        if (strNumber == null || strNumber.isEmpty()) return false;
        String number = strNumber.replace(",", "."); //R$ 5,00 USD 5.00
        return (number.matches("[-+]?[0-9]*\\.?[0-9]+"));
    }
}

