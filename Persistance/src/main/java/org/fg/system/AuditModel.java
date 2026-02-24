package org.fg.system;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.apache.hadoop.fs.store.audit.AuditEntryPoint;
import org.fg.BaseModel;

@Entity
@Table(name = "audit")
public class AuditModel extends BaseModel {
    private String userName;
    private
    private String message;
}
