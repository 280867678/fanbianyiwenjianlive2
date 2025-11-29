package android.databinding;

import android.support.annotation.AbstractC0209ag;
import java.io.Serializable;

/* loaded from: classes3.dex */
public class ObservableField<T> extends AbstractC0167b implements Serializable {
    static final long serialVersionUID = 1;
    private T mValue;

    public ObservableField(T t) {
        this.mValue = t;
    }

    public ObservableField() {
    }

    public ObservableField(AbstractC0189s... sVarArr) {
        super(sVarArr);
    }

    @AbstractC0209ag
    public T get() {
        return this.mValue;
    }

    public void set(T t) {
        if (t != this.mValue) {
            this.mValue = t;
            notifyChange();
        }
    }
}
