package frc.robot.math;

/** Add your docs here. */
public class Conversions {

    public static double[] Meters = {
        1.68,
        2.0,
        2.35,
        3.0
    };
    public static double[] RPM = {
        2360,
        2450,
        2540,
        2750
    };
    private static int lenght = Meters.length;
    private static double outputRPM;
    
    public static double distanceToRPM(double actualMeters){
        if (actualMeters > Meters[0] && actualMeters < Meters[lenght]){
            for(int i = lenght; i >= 0; i--){
                if (actualMeters > Meters[i]) {
                    outputRPM = RPM[i] + (RPM[i+1] - RPM[i])*((actualMeters - Meters[1]) / (Meters[i+1] - Meters[i]));
                }
            }
        }
        else {
            outputRPM = 0;
        }
        return outputRPM;
    }

}
