package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveSubsystem extends SubsystemBase {

    private final SparkMax leftFront = new SparkMax(15, MotorType.kBrushed);
    private final SparkMax leftRear = new SparkMax(10, MotorType.kBrushed);
    private final SparkMax rightFront = new SparkMax(21, MotorType.kBrushed);
    private final SparkMax rightRear = new SparkMax(2, MotorType.kBrushed);

    private final DifferentialDrive robotDrive;

    public DriveSubsystem() {
        SparkMaxConfig leftConfig = new SparkMaxConfig();
        SparkMaxConfig rightConfig = new SparkMaxConfig();
        rightConfig.inverted(true);

        leftFront.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        leftRear.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        rightFront.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        rightRear.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        robotDrive = new DifferentialDrive(
            speed -> {
                leftFront.set(speed);
                leftRear.set(speed);
            },
            speed -> {
                rightFront.set(speed);
                rightRear.set(speed);
            }
        );
    }

    public void arcadeDrive(double fwd, double rot) {
        robotDrive.arcadeDrive(fwd, rot);
    }

    @Override
    public void periodic() {
    }
}
