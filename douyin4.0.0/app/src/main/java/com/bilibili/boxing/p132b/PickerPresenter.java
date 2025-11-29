package com.bilibili.boxing.p132b;

import android.text.TextUtils;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.p133a.IAlbumTaskCallback;
import com.bilibili.boxing.model.p133a.IMediaTaskCallback;
import com.bilibili.boxing.p132b.PickerContract;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.bilibili.boxing.b.b */
/* loaded from: classes.dex */
public class PickerPresenter implements PickerContract.AbstractC1801a {

    /* renamed from: a */
    private PickerContract.AbstractC1802b f11941a;

    /* renamed from: b */
    private int f11942b;

    /* renamed from: c */
    private int f11943c;

    /* renamed from: d */
    private boolean f11944d;

    /* renamed from: e */
    private String f11945e;

    /* renamed from: f */
    private C1804b f11946f = new C1804b(this);

    /* renamed from: g */
    private C1803a f11947g = new C1803a(this);

    public PickerPresenter(PickerContract.AbstractC1802b bVar) {
        this.f11941a = bVar;
        this.f11941a.mo31902a(this);
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1801a
    /* renamed from: a */
    public void mo31896a(int i, String str) {
        this.f11945e = str;
        if (i == 0) {
            this.f11941a.mo31615b();
            this.f11943c = 0;
        }
        BoxingManager.m31870a().m31869a(this.f11941a.mo31898c(), i, str, this.f11946f);
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1801a
    /* renamed from: a */
    public void mo31897a() {
        BoxingManager.m31870a().m31868a(this.f11941a.mo31898c(), this.f11947g);
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1801a
    /* renamed from: b */
    public void mo31891b() {
        this.f11941a = null;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1801a
    /* renamed from: c */
    public boolean mo31890c() {
        return this.f11943c < this.f11942b;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1801a
    /* renamed from: d */
    public boolean mo31889d() {
        return !this.f11944d;
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1801a
    /* renamed from: e */
    public void mo31888e() {
        this.f11943c++;
        this.f11944d = true;
        mo31896a(this.f11943c, this.f11945e);
    }

    @Override // com.bilibili.boxing.p132b.PickerContract.AbstractC1801a
    /* renamed from: a */
    public void mo31892a(List<BaseMedia> list, List<BaseMedia> list2) {
        if (!(list == null || list.size() == 0)) {
            HashMap hashMap = new HashMap(list.size());
            for (BaseMedia baseMedia : list) {
                if (baseMedia instanceof ImageMedia) {
                    ImageMedia imageMedia = (ImageMedia) baseMedia;
                    imageMedia.setSelected(false);
                    hashMap.put(imageMedia.getPath(), imageMedia);
                } else {
                    return;
                }
            }
            if (list2 != null && list2.size() >= 0) {
                for (BaseMedia baseMedia2 : list2) {
                    if (hashMap.containsKey(baseMedia2.getPath())) {
                        ((ImageMedia) hashMap.get(baseMedia2.getPath())).setSelected(true);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PickerPresenter.java */
    /* renamed from: com.bilibili.boxing.b.b$b */
    /* loaded from: classes.dex */
    public static class C1804b implements IMediaTaskCallback<BaseMedia> {

        /* renamed from: a */
        private WeakReference<PickerPresenter> f11949a;

        C1804b(PickerPresenter bVar) {
            this.f11949a = new WeakReference<>(bVar);
        }

        /* renamed from: a */
        private PickerPresenter m31886a() {
            return this.f11949a.get();
        }

        @Override // com.bilibili.boxing.model.p133a.IMediaTaskCallback
        /* renamed from: a */
        public void mo31871a(List<BaseMedia> list, int i) {
            PickerPresenter a = m31886a();
            if (a != null) {
                PickerContract.AbstractC1802b bVar = a.f11941a;
                if (bVar != null) {
                    bVar.mo6687a(list, i);
                }
                a.f11942b = i / 1000;
                a.f11944d = false;
            }
        }

        @Override // com.bilibili.boxing.model.p133a.IMediaTaskCallback
        /* renamed from: a */
        public boolean mo31872a(String str) {
            return TextUtils.isEmpty(str) || !new File(str).exists();
        }
    }

    /* compiled from: PickerPresenter.java */
    /* renamed from: com.bilibili.boxing.b.b$a */
    /* loaded from: classes.dex */
    private static class C1803a implements IAlbumTaskCallback {

        /* renamed from: a */
        private WeakReference<PickerPresenter> f11948a;

        C1803a(PickerPresenter bVar) {
            this.f11948a = new WeakReference<>(bVar);
        }

        /* renamed from: a */
        private PickerPresenter m31887a() {
            return this.f11948a.get();
        }

        @Override // com.bilibili.boxing.model.p133a.IAlbumTaskCallback
        /* renamed from: a */
        public void mo31873a(List<AlbumEntity> list) {
            PickerPresenter a = m31887a();
            if (a != null && a.f11941a != null) {
                a.f11941a.mo31618a(list);
            }
        }
    }
}
