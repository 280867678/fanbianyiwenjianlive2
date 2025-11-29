package com.chad.library.adapter.base.z;

import kotlin.Metadata;

/* compiled from: SectionEntity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/chad/library/adapter/base/entity/SectionEntity;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "isHeader", "", "()Z", "itemType", "", "getItemType", "()I", "Companion", "com.github.CymChad.brvah"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public interface c extends com.chad.library.adapter.base.z.b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f4316a = a.f4321c;

    /* renamed from: b  reason: collision with root package name */
    public static final int f4317b = -100;

    /* renamed from: c  reason: collision with root package name */
    public static final int f4318c = -99;

    /* compiled from: SectionEntity.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f4319a = -100;

        /* renamed from: b  reason: collision with root package name */
        public static final int f4320b = -99;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ a f4321c = new a();

        private a() {
        }
    }

    /* compiled from: SectionEntity.kt */
    /* loaded from: classes.dex */
    public static final class b {
        public static int a(c cVar) {
            return cVar.b() ? -99 : -100;
        }
    }

    @Override // com.chad.library.adapter.base.z.b
    int a();

    boolean b();
}
