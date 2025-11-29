package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

/* loaded from: classes3.dex */
public class SubstituteLoggerFactory implements ILoggerFactory {

    /* renamed from: a */
    public final List f44441a = new ArrayList();

    @Override // org.slf4j.ILoggerFactory
    /* renamed from: a */
    public Logger mo266a(String str) {
        synchronized (this.f44441a) {
            this.f44441a.add(str);
        }
        return NOPLogger.f44439b;
    }

    /* renamed from: a */
    public List m267a() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f44441a) {
            arrayList.addAll(this.f44441a);
        }
        return arrayList;
    }
}
