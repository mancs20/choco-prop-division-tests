package org.chocosolver.examples.integer;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.variables.IntVar;

public final class DivisionPropagatorInitialProp {

    // args: xLB xUB yLB yUB zLB zUB
    public static void main(String[] args) {
        if (args.length != 6) {
            System.err.println("Usage: DivisionPropagatorInitialProp xLB xUB yLB yUB zLB zUB");
            System.exit(2);
        }

        int xLB = Integer.parseInt(args[0]);
        int xUB = Integer.parseInt(args[1]);
        int yLB = Integer.parseInt(args[2]);
        int yUB = Integer.parseInt(args[3]);
        int zLB = Integer.parseInt(args[4]);
        int zUB = Integer.parseInt(args[5]);

        Model model = new Model("division-propagation-only");

        IntVar x = model.intVar("x", xLB, xUB, true);
        IntVar y = model.intVar("y", yLB, yUB, true);
        IntVar z = model.intVar("z", zLB, zUB, true);

        model.div(y, z, x).post(); // x = y / z
        // it assures that z != 0, and x is rounding towards 0.

//        System.out.println("For the constraint x / y = z");
//        System.out.println("BEFORE propagation: x=[" + xLB + "," + xUB + "], y=[" + yLB + "," + yUB + "], z=[" + zLB + "," + zUB + "]");
        Solver solver = model.getSolver();
        boolean sat = solver.solve();
//        System.out.println("AFTER propagation: x=[" + x.getLB() + "," + x.getUB() + "], y=[" + y.getLB() + "," + y.getUB() + "], z=[" + z.getLB() + "," + z.getUB() + "]");
        if (sat) {
            System.out.println(x.getLB() + " " + x.getUB() + " " + y.getLB() + " " + y.getUB() + " " + z.getLB() + " " + z.getUB());
        } else {
            System.out.println("UNSAT");
        }

    }
}
