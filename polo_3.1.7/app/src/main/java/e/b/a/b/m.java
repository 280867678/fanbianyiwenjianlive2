package e.b.a.b;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import com.blankj.utilcode.util.Utils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SPUtils.java */
@SuppressLint({"ApplySharedPref"})
/* loaded from: classes.dex */
public final class m {

    /* renamed from: b  reason: collision with root package name */
    public static final Map<String, m> f7905b = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public SharedPreferences f7906a;

    public m(String str, int i2) {
        this.f7906a = Utils.c().getSharedPreferences(str, i2);
    }

    public static m a() {
        return c("", 0);
    }

    public static m c(String str, int i2) {
        if (e(str)) {
            str = "spUtils";
        }
        m mVar = f7905b.get(str);
        if (mVar == null) {
            synchronized (m.class) {
                mVar = f7905b.get(str);
                if (mVar == null) {
                    mVar = new m(str, i2);
                    f7905b.put(str, mVar);
                }
            }
        }
        return mVar;
    }

    public static m d(String str) {
        return c(str, 0);
    }

    public static boolean e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public void b(@NonNull String str, String str2) {
        if (str != null) {
            a(str, str2, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f7906a.edit().putString(str, str2).commit();
        } else {
            this.f7906a.edit().putString(str, str2).apply();
        }
    }

    public void b(@NonNull String str, int i2) {
        if (str != null) {
            a(str, i2, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public String a(@NonNull String str, String str2) {
        if (str != null) {
            return this.f7906a.getString(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, long j) {
        if (str != null) {
            a(str, j, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, int i2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f7906a.edit().putInt(str, i2).commit();
        } else {
            this.f7906a.edit().putInt(str, i2).apply();
        }
    }

    public long b(@NonNull String str) {
        if (str != null) {
            return a(str, -1L);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public String c(@NonNull String str) {
        if (str != null) {
            return a(str, "");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, boolean z) {
        if (str != null) {
            a(str, z, false);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public int a(@NonNull String str, int i2) {
        if (str != null) {
            return this.f7906a.getInt(str, i2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void c(@NonNull String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f7906a.edit().remove(str).commit();
        } else {
            this.f7906a.edit().remove(str).apply();
        }
    }

    public void a(@NonNull String str, long j, boolean z) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            this.f7906a.edit().putLong(str, j).commit();
        } else {
            this.f7906a.edit().putLong(str, j).apply();
        }
    }

    public long a(@NonNull String str, long j) {
        if (str != null) {
            return this.f7906a.getLong(str, j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, boolean z, boolean z2) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z2) {
            this.f7906a.edit().putBoolean(str, z).commit();
        } else {
            this.f7906a.edit().putBoolean(str, z).apply();
        }
    }

    public boolean a(@NonNull String str) {
        if (str != null) {
            return a(str, false);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public boolean a(@NonNull String str, boolean z) {
        if (str != null) {
            return this.f7906a.getBoolean(str, z);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }
}
