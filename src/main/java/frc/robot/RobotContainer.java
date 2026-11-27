package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import frc.robot.subsystems.DriveSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;

public class RobotContainer {

    // Şase Subsystem'i
    private final DriveSubsystem m_driveSubsystem = new DriveSubsystem();

    // Sürücü kumandası (Örn: USB port 0'daki bir Logitech veya Xbox kolu)
    private final Joystick m_driverController = new Joystick(0);

    public RobotContainer() {
        configureButtonBindings();

        // Varsayılan Sürüş Komutu (Arcade Drive örneği: Sol joystick Y ekseni ileri/geri, Sağ X ekseni dönme)
        m_driveSubsystem.setDefaultCommand(
            new RunCommand(
                () -> m_driveSubsystem.arcadeDrive(
                    -m_driverController.getY(), // İleri/Geri (Ters olabilir, eksi (-) işareti yönü değiştirmek içindir)
                    m_driverController.getX()   // Dönüş
                ),
                m_driveSubsystem
            )
        );
    }

    private void configureButtonBindings() {
        // Tuş atamaları buraya yapılır
    }

    public Command getAutonomousCommand() {
        return null; // Otonom kodunuzu buraya ekleyebilirsiniz
    }
}