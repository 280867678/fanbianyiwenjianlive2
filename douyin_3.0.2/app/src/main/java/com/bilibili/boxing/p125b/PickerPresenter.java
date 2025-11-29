package com.bilibili.boxing.p125b;

import android.text.TextUtils;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.p126a.IAlbumTaskCallback;
import com.bilibili.boxing.model.p126a.IMediaTaskCallback;
import com.bilibili.boxing.p125b.PickerContract;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.bilibili.boxing.b.b */
/* loaded from: classes.dex */
public class PickerPresenter implements PickerContract.AbstractC1589a {

    /* renamed from: a */
    private PickerContract.AbstractC1590b f10411a;

    /* renamed from: b */
    private int f10412b;

    /* renamed from: c */
    private int f10413c;

    /* renamed from: d */
    private boolean f10414d;

    /* renamed from: e */
    private String f10415e;

    /* renamed from: f */
    private C1592b f10416f = new C1592b(this);

    /* renamed from: g */
    private C1591a f10417g = new C1591a(this);

    public PickerPresenter(PickerContract.AbstractC1590b bVar) {
        this.f10411a = bVar;
        this.f10411a.mo28052a(this);
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1589a
    /* renamed from: a */
    public void mo28046a(int i, String str) {
        this.f10415e = str;
        if (i == 0) {
            this.f10411a.mo27736b();
            this.f10413c = 0;
        }
        BoxingManager.m28020a().m28019a(this.f10411a.mo28048c(), i, str, this.f10416f);
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1589a
    /* renamed from: a */
    public void mo28047a() {
        BoxingManager.m28020a().m28018a(this.f10411a.mo28048c(), this.f10417g);
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1589a
    /* renamed from: b */
    public void mo28041b() {
        this.f10411a = null;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1589a
    /* renamed from: c */
    public boolean mo28040c() {
        return this.f10413c < this.f10412b;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1589a
    /* renamed from: d */
    public boolean mo28039d() {
        return !this.f10414d;
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1589a
    /* renamed from: e */
    public void mo28038e() {
        this.f10413c++;
        this.f10414d = true;
        mo28046a(this.f10413c, this.f10415e);
    }

    @Override // com.bilibili.boxing.p125b.PickerContract.AbstractC1589a
    /* renamed from: a */
    public void mo28042a(List<BaseMedia> list, List<BaseMedia> list2) {
        if (!(list == null || list.size() == 0)) {
            HashMap hashMap = new HashMap(list.size());
            for (BaseMedia baseMedia : list) {
                if (baseMedia instanceof ImageMedia) {
                    ImageMedia imageMedia = (ImageMedia) baseMedia;
                    imageMedia.m27938a(false);
                    hashMap.put(imageMedia.m27944d(), imageMedia);
                } else {
                    return;
                }
            }
            if (list2 != null && list2.size() >= 0) {
                for (BaseMedia baseMedia2 : list2) {
                    if (hashMap.containsKey(baseMedia2.m27944d())) {
                        ((ImageMedia) hashMap.get(baseMedia2.m27944d())).m27938a(true);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PickerPresenter.java */
    /* renamed from: com.bilibili.boxing.b.b$b */
    /* loaded from: classes.dex */
    public static class C1592b implements IMediaTaskCallback<BaseMedia> {

        /* renamed from: a */
        private WeakReference<PickerPresenter> f10419a;

        C1592b(PickerPresenter bVar) {
            this.f10419a = new WeakReference<>(bVar);
        }

        /* renamed from: a */
        private PickerPresenter m28036a() {
            return this.f10419a.get();
        }

        @Override // com.bilibili.boxing.model.p126a.IMediaTaskCallback
        /* renamed from: a */
        public void mo28021a(List<BaseMedia> list, int i) {
            PickerPresenter a = m28036a();
            if (a != null) {
                PickerContract.AbstractC1590b bVar = a.f10411a;
                if (bVar != null) {
                    bVar.mo6512a(list, i);
                }
                a.f10412b = i / 1000;
                a.f10414d = false;
            }
        }

        @Override // com.bilibili.boxing.model.p126a.IMediaTaskCallback
        /* renamed from: a */
        public boolean mo28022a(String str) {
            return TextUtils.isEmpty(str) || !new File(str).exists();
        }
    }

    /* compiled from: PickerPresenter.java */
    /* renamed from: com.bilibili.boxing.b.b$a */
    /* loaded from: classes.dex */
    private static class C1591a implements IAlbumTaskCallback {

        /* renamed from: a */
        private WeakReference<PickerPresenter> f10418a;

        C1591a(PickerPresenter bVar) {
            this.f10418a = new WeakReference<>(bVar);
        }

        /* renamed from: a */
        private PickerPresenter m28037a() {
            return this.f10418a.get();
        }

        @Override // com.bilibili.boxing.model.p126a.IAlbumTaskCallback
        /* renamed from: a */
        public void mo28023a(List<AlbumEntity> list) {
            PickerPresenter a = m28037a();
            if (a != null && a.f10411a != null) {
                a.f10411a.mo27739a(list);
            }
        }
    }
}
