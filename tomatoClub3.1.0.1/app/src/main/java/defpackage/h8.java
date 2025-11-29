package defpackage;

import com.fm.openinstall.model.AppData;
import com.fm.openinstall.model.a;

/* renamed from: h8  reason: default package */
/* loaded from: classes.dex */
public abstract class h8 implements i8 {
    public abstract void a(AppData appData);

    @Override // defpackage.i8
    public void a(AppData appData, a aVar) {
        if (aVar == null && appData != null && !appData.isEmpty()) {
            a(appData);
        }
    }
}
