package tencent.p740x3;

import android.os.FileObserver;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.d7 */
/* loaded from: classes.dex */
public final class FileObserverC6388d7 extends FileObserver {

    /* renamed from: a */
    public AbstractC6343a7 f24194a;

    /* renamed from: b */
    public String f24195b;

    public FileObserverC6388d7(String str, AbstractC6343a7 a7Var) {
        super(str);
        this.f24195b = str;
        this.f24194a = a7Var;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        List asList;
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            if ((i & 8) != 0) {
                sb.append(this.f24195b + "/" + str + " is written and closed\n");
                sb.toString();
                C6355b7 b7Var = (C6355b7) this.f24194a;
                Objects.requireNonNull(b7Var);
                File file = new File(outline.m3653M(outline.m3646T(C5708a.m2865v()), File.separator, str));
                if (file.exists() && (asList = Arrays.asList(file)) != null && asList.size() != 0) {
                    b7Var.mo1542e(new C6371c7(b7Var, asList));
                }
            }
        }
    }
}
