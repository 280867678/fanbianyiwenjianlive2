package com.lody.virtual.client.ipc;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.helper.compat.ContentProviderCompat;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class ProviderCall {

    /* loaded from: classes2.dex */
    public static final class Builder {
        public String arg;
        public String auth;
        public Bundle bundle = new Bundle();
        public Context context;
        public String method;

        public Builder(Context context, String str) {
            this.context = context;
            this.auth = str;
        }

        public Builder addArg(String str, Object obj) {
            if (obj != null) {
                if (obj instanceof Boolean) {
                    this.bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    this.bundle.putInt(str, ((Integer) obj).intValue());
                } else if (obj instanceof String) {
                    this.bundle.putString(str, (String) obj);
                } else if (obj instanceof Serializable) {
                    this.bundle.putSerializable(str, (Serializable) obj);
                } else if (obj instanceof Bundle) {
                    this.bundle.putBundle(str, (Bundle) obj);
                } else if (obj instanceof Parcelable) {
                    this.bundle.putParcelable(str, (Parcelable) obj);
                } else {
                    throw new IllegalArgumentException("Unknown type " + obj.getClass() + " in Bundle.");
                }
            }
            return this;
        }

        public Builder arg(String str) {
            this.arg = str;
            return this;
        }

        public Bundle call() {
            return ProviderCall.call(this.auth, this.context, this.method, this.arg, this.bundle);
        }

        public Builder methodName(String str) {
            this.method = str;
            return this;
        }
    }

    public static Bundle call(String str, String str2, String str3, Bundle bundle) {
        return call(str, VirtualCore.get().getContext(), str2, str3, bundle);
    }

    public static Bundle call(String str, Context context, String str2, String str3, Bundle bundle) {
        return ContentProviderCompat.call(context, Uri.parse("content://" + str), str2, str3, bundle);
    }
}
