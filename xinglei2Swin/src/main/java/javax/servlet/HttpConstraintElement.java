package javax.servlet;

import javax.servlet.annotation.ServletSecurity.EmptyRoleSemantic;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;

public class HttpConstraintElement {
    private EmptyRoleSemantic emptyRoleSemantic;
    private String[] rolesAllowed;
    private TransportGuarantee transportGuarantee;

    public HttpConstraintElement() {
        this(EmptyRoleSemantic.PERMIT);
    }

    public HttpConstraintElement(EmptyRoleSemantic emptyRoleSemantic) {
        this(emptyRoleSemantic, TransportGuarantee.NONE, new String[0]);
    }

    public HttpConstraintElement(TransportGuarantee transportGuarantee, String... strArr) {
        this(EmptyRoleSemantic.PERMIT, transportGuarantee, strArr);
    }

    public HttpConstraintElement(EmptyRoleSemantic emptyRoleSemantic, TransportGuarantee transportGuarantee, String... strArr) {
        if (emptyRoleSemantic == EmptyRoleSemantic.DENY) {
            if (strArr.length > 0) {
                throw new IllegalArgumentException("Deny semantic with rolesAllowed");
            }
        }
        this.emptyRoleSemantic = emptyRoleSemantic;
        this.transportGuarantee = transportGuarantee;
        this.rolesAllowed = strArr;
    }

    public EmptyRoleSemantic getEmptyRoleSemantic() {
        return this.emptyRoleSemantic;
    }

    public TransportGuarantee getTransportGuarantee() {
        return this.transportGuarantee;
    }

    public String[] getRolesAllowed() {
        return this.rolesAllowed;
    }
}
