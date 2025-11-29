package javax.xml.validation;

/* loaded from: classes.dex */
public abstract class Schema {
    public abstract Validator newValidator();

    public abstract ValidatorHandler newValidatorHandler();

    protected Schema() {
    }
}
