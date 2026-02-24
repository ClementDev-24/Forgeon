package org.fg;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;


@Data
@AllArgsConstructor
@MappedSuperclass
public class BaseModel {
    public BaseModel() {
        updatedAt = createdAt = System.currentTimeMillis() / 1000;
    }

    @Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid")
    @Column(name = "id", unique = true, columnDefinition = "character varying")
    private String id;
    private long createdAt;
    private long updatedAt;
}