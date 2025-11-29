package com.huawei.hms.update.p352e;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.huawei.hms.p331i.ResourceLoaderUtil;

/* renamed from: com.huawei.hms.update.e.l */
/* loaded from: classes.dex */
public final class PromptDialogs {

    /* compiled from: PromptDialogs.java */
    /* renamed from: com.huawei.hms.update.e.l$b */
    /* loaded from: classes.dex */
    public static class C3470b extends AbstractC3468a {
        public C3470b() {
            super();
        }

        @Override // com.huawei.hms.update.p352e.PromptDialogs.AbstractC3468a, com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AlertDialog mo7854a() {
            return super.mo7854a();
        }

        @Override // com.huawei.hms.update.p352e.PromptDialogs.AbstractC3468a
        /* renamed from: h */
        protected int mo7853h() {
            return ResourceLoaderUtil.m8237c("hms_check_failure");
        }
    }

    /* compiled from: PromptDialogs.java */
    /* renamed from: com.huawei.hms.update.e.l$c */
    /* loaded from: classes.dex */
    public static class C3471c extends AbstractC3468a {
        public C3471c() {
            super();
        }

        @Override // com.huawei.hms.update.p352e.PromptDialogs.AbstractC3468a, com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AlertDialog mo7854a() {
            return super.mo7854a();
        }

        @Override // com.huawei.hms.update.p352e.PromptDialogs.AbstractC3468a
        /* renamed from: h */
        protected int mo7853h() {
            return ResourceLoaderUtil.m8237c("hms_download_failure");
        }
    }

    /* compiled from: PromptDialogs.java */
    /* renamed from: com.huawei.hms.update.e.l$d */
    /* loaded from: classes.dex */
    public static class C3472d extends AbstractC3468a {
        public C3472d() {
            super();
        }

        @Override // com.huawei.hms.update.p352e.PromptDialogs.AbstractC3468a, com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AlertDialog mo7854a() {
            return super.mo7854a();
        }

        @Override // com.huawei.hms.update.p352e.PromptDialogs.AbstractC3468a
        /* renamed from: h */
        protected int mo7853h() {
            return ResourceLoaderUtil.m8237c("hms_download_no_space");
        }
    }

    /* compiled from: PromptDialogs.java */
    /* renamed from: com.huawei.hms.update.e.l$a */
    /* loaded from: classes.dex */
    private static abstract class AbstractC3468a extends AbstractC3454c {
        /* renamed from: h */
        protected abstract int mo7853h();

        private AbstractC3468a() {
        }

        @Override // com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public AlertDialog mo7854a() {
            AlertDialog.Builder builder = new AlertDialog.Builder(m7873f(), m7872g());
            builder.setMessage(mo7853h());
            builder.setPositiveButton(m7855i(), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.update.e.l.a.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractC3468a.this.m7874e();
                }
            });
            return builder.create();
        }

        /* renamed from: i */
        protected int m7855i() {
            return ResourceLoaderUtil.m8237c("hms_confirm");
        }
    }
}
