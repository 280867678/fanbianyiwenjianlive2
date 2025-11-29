package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Config.Option;
import com.alipay.sdk.util.i;

final class AutoValue_Config_Option<T> extends Option<T> {
    private final String id;
    private final Object token;
    private final Class<T> valueClass;

    AutoValue_Config_Option(String str, Class<T> cls, @Nullable Object obj) {
        if (str != null) {
            this.id = str;
            if (cls != null) {
                this.valueClass = cls;
                this.token = obj;
                return;
            }
            throw new NullPointerException("Null valueClass");
        }
        throw new NullPointerException("Null id");
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public Class<T> getValueClass() {
        return this.valueClass;
    }

    @Nullable
    public Object getToken() {
        return this.token;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Option{id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", valueClass=");
        stringBuilder.append(this.valueClass);
        stringBuilder.append(", token=");
        stringBuilder.append(this.token);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Option)) {
            return false;
        }
        Option option = (Option) obj;
        if (this.id.equals(option.getId()) && this.valueClass.equals(option.getValueClass())) {
            Object obj2 = this.token;
            if (obj2 == null) {
                if (option.getToken() == null) {
                    return z;
                }
            } else if (obj2.equals(option.getToken()) != null) {
                return z;
            }
        }
        z = false;
        return z;
    }

    public int hashCode() {
        int hashCode = (((this.id.hashCode() ^ 1000003) * 1000003) ^ this.valueClass.hashCode()) * 1000003;
        Object obj = this.token;
        return hashCode ^ (obj == null ? 0 : obj.hashCode());
    }
}
