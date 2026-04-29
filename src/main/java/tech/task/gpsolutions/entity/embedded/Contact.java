package tech.task.gpsolutions.entity.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Contact {
    @Column
    private String phone;

    @Column
    private String email;
}
