package com.chad.library.adapter.base.entity;

import kotlin.Metadata;

/* compiled from: SectionEntity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m3940d2 = {"Lcom/chad/library/adapter/base/entity/SectionEntity;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "isHeader", "", "()Z", "itemType", "", "getItemType", "()I", "Companion", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.f.c  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public interface SectionEntity extends MultiItemEntity {

    /* renamed from: a */
    public static final C2320a f14508a = C2320a.f14513c;

    /* renamed from: b */
    public static final int f14509b = -100;

    /* renamed from: c */
    public static final int f14510c = -99;

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    /* renamed from: a */
    int mo26985a();

    /* renamed from: b */
    boolean m26984b();

    /* compiled from: SectionEntity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.f.c$b */
    /* loaded from: classes.dex */
    public static final class C2321b {
        /* renamed from: a */
        public static int m26983a(SectionEntity cVar) {
            return cVar.m26984b() ? -99 : -100;
        }
    }

    /* compiled from: SectionEntity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3940d2 = {"Lcom/chad/library/adapter/base/entity/SectionEntity$Companion;", "", "()V", "HEADER_TYPE", "", "NORMAL_TYPE", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.f.c$a */
    /* loaded from: classes.dex */
    public static final class C2320a {

        /* renamed from: a */
        public static final int f14511a = -100;

        /* renamed from: b */
        public static final int f14512b = -99;

        /* renamed from: c */
        static final /* synthetic */ C2320a f14513c = new C2320a();

        private C2320a() {
        }
    }
}
