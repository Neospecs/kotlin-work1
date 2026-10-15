// COMP2850 Portfolio: Week 1
// Program to compute area of a triangle

import kotlin.math.sqrt
import kotlin.system.exitProcess


fun main(args: Array<String>) {

    var Area = 1.0

    if (args.size < 3) {

        println("Error: values for a, b, c required on command line")

        exitProcess(1)

    }


    // A = sqrt(s*(s-a)(s-b)(s-c))

    val s = ((args[0].toDouble() + args[1].toDouble() + args[2].toDouble()) / 2.0)

    Area = Math.sqrt(s * (s - args[0].toDouble()) * (s - args[1].toDouble()) * (s - args[2].toDouble()))

    System.out.printf("Area = %.5f\n", Area)

    

}
