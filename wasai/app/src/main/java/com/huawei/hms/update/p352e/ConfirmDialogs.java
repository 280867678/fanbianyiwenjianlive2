package com.huawei.hms.update.p352e;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.huawei.hms.p331i.ResourceLoaderUtil;

/* renamed from: com.huawei.hms.update.e.f */
/* loaded from: classes.dex */
public final class ConfirmDialogs {

    /* compiled from: ConfirmDialogs.java */
    /* renamed from: com.huawei.hms.update.e.f$b */
    /* loaded from: classes.dex */
    public static class C3460b extends AbstractC3457a {
        public C3460b() {
            super();
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a, com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AlertDialog mo7854a() {
            return super.mo7854a();
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: h */
        protected int mo7868h() {
            return ResourceLoaderUtil.m8237c("hms_update_nettype");
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: i */
        protected int mo7867i() {
            return ResourceLoaderUtil.m8237c("hms_update_continue");
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: j */
        protected int mo7866j() {
            return ResourceLoaderUtil.m8237c("hms_cancel");
        }
    }

    /* compiled from: ConfirmDialogs.java */
    /* renamed from: com.huawei.hms.update.e.f$c */
    /* loaded from: classes.dex */
    public static class C3461c extends AbstractC3457a {
        public C3461c() {
            super();
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a, com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AlertDialog mo7854a() {
            return super.mo7854a();
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: h */
        protected int mo7868h() {
            return ResourceLoaderUtil.m8237c("hms_download_retry");
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: i */
        protected int mo7867i() {
            return ResourceLoaderUtil.m8237c("hms_retry");
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: j */
        protected int mo7866j() {
            return ResourceLoaderUtil.m8237c("hms_cancel");
        }
    }

    /* compiled from: ConfirmDialogs.java */
    /* renamed from: com.huawei.hms.update.e.f$d */
    /* loaded from: classes.dex */
    public static class C3462d extends AbstractC3457a {
        public C3462d() {
            super();
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a, com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AlertDialog mo7854a() {
            return super.mo7854a();
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: h */
        protected int mo7868h() {
            return ResourceLoaderUtil.m8237c("hms_abort_message");
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: i */
        protected int mo7867i() {
            return ResourceLoaderUtil.m8237c("hms_abort");
        }

        @Override // com.huawei.hms.update.p352e.ConfirmDialogs.AbstractC3457a
        /* renamed from: j */
        protected int mo7866j() {
            return ResourceLoaderUtil.m8237c("hms_cancel");
        }
    }

    /* compiled from: ConfirmDialogs.java */
    /* renamed from: com.huawei.hms.update.e.f$a */
    /* loaded from: classes.dex */
    private static abstract class AbstractC3457a extends AbstractC3454c {
        /* renamed from: h */
        protected abstract int mo7868h();

        /* renamed from: i */
        protected abstract int mo7867i();

        /* renamed from: j */
        protected abstract int mo7866j();

        private AbstractC3457a() {
        }

        @Override // com.huawei.hms.update.p352e.AbstractC3454c
        /* renamed from: a */
        public AlertDialog mo7854a() {
            AlertDialog.Builder builder = new AlertDialog.Builder(m7873f(), m7872g());
            builder.setMessage(mo7868h());
            builder.setPositiveButton(mo7867i(), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.update.e.f.a.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractC3457a.this.m7874e();
                }
            });
            builder.setNegativeButton(mo7866j(), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.update.e.f.a.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractC3457a.this.m7877b();
                }
            });
            return builder.create();
        }
    }
}
