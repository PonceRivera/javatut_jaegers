package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class kitbot extends SubsystemBase {
    private SparkMax m_Disparo;
    private static final MotorType kMotorType = MotorType.kBrushed;

    public kitbot(){
        m_Disparo = new SparkMax(5, kMotorType);
        SparkMaxConfig config = new SparkMaxConfig();
        config
        .inverted(true)
        .idleMode(IdleMode.kBrake);
        m_Disparo.configure(config, ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);
    }
    public Command Disparo(){
        return runOnce(()-> {
            m_Disparo.set(0.5);
        }).andThen(runOnce(()-> {
            m_Disparo.set(0);
        }));
    }
}