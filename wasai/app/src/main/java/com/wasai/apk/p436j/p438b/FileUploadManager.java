package com.wasai.apk.p436j.p438b;

import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p436j.ToastUtil;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.wasai.apk.j.b.a */
/* loaded from: classes2.dex */
public class FileUploadManager {
    /* renamed from: a */
    public static void m3920a(final List<UploadTask> list, final OnCommonListener<Boolean> aVar) {
        if (list != null && list.size() > 0) {
            m3919b(list.get(0), new OnCommonListener<UploadTask>() { // from class: com.wasai.apk.j.b.a.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(UploadTask cVar) {
                    OnCommonListener aVar2;
                    boolean z = false;
                    if (!cVar.f23052e) {
                        ToastUtil.m3820a(cVar.f23053f);
                        OnCommonListener aVar3 = OnCommonListener.this;
                        if (aVar3 != null) {
                            aVar3.mo3663a(false);
                            return;
                        }
                        return;
                    }
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = true;
                            break;
                        }
                        UploadTask cVar2 = (UploadTask) it2.next();
                        if (!cVar2.f23052e) {
                            FileUploadManager.m3919b(cVar2, this);
                            break;
                        }
                    }
                    if (z && (aVar2 = OnCommonListener.this) != null) {
                        aVar2.mo3663a(true);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3919b(UploadTask cVar, OnCommonListener<UploadTask> aVar) {
        if (cVar.f23051d) {
            new VideoUploader().m3902a(cVar, aVar);
        } else {
            new PictureUploader().m3914a(cVar, aVar);
        }
    }
}
