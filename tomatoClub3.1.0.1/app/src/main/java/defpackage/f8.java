package defpackage;

import com.fm.openinstall.model.AppData;
import com.fm.openinstall.model.a;

/* renamed from: f8  reason: default package */
/* loaded from: classes.dex */
public abstract class f8 implements g8 {
    public abstract void a(AppData appData);

    @Override // defpackage.g8
    public void a(AppData appData, a aVar) {
        if (appData == null) {
            appData = new AppData();
        }
        a(appData);
    }
}
