package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.view.AbstractC13951f;
import java.util.ArrayList;
import java.util.List;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.x */
/* loaded from: classes5.dex */
public class C13599x implements AbstractC13598w {
    public C13599x(Context context, AbstractC13951f fVar) {
        new C18767b();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13598w
    /* renamed from: a */
    public List<JCCoreUserData> mo25937a(String str) {
        List<JCCoreUserData> j = C13472a.m26100a().m26049j();
        if (JCCoreHttpInterface.isNull(str)) {
            return j;
        }
        ArrayList arrayList = new ArrayList();
        for (JCCoreUserData jCCoreUserData : j) {
            if (!("" + jCCoreUserData.getNickname()).contains(str)) {
                if (("" + jCCoreUserData.getName()).contains(str)) {
                }
            }
            arrayList.add(jCCoreUserData);
        }
        return arrayList;
    }
}
