package com.limit.cache.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.basics.frame.widget.C3323f;
import com.blankj.utilcode.util.C3369l;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5062h;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.SheetFolderAdapter;
import com.limit.cache.bean.SheetFolder;
import com.limit.cache.bean.SheetFolderList;
import com.limit.cache.p337d.C5357l;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;

/* loaded from: classes.dex */
public class CreateSheetDialog extends AbsDialogFragment {

    /* renamed from: a */
    private String f20794a;

    /* renamed from: b */
    private Activity f20795b;

    /* renamed from: c */
    private RecyclerView f20796c;

    /* renamed from: d */
    private View f20797d;

    /* renamed from: e */
    private SheetFolderAdapter f20798e;

    /* renamed from: f */
    private EditText f20799f;

    /* renamed from: g */
    private View f20800g;

    /* renamed from: h */
    private boolean f20801h;

    /* renamed from: i */
    private AbstractC5387d f20802i;

    /* renamed from: j */
    private boolean f20803j;

    /* renamed from: k */
    private View f20804k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$a */
    /* loaded from: classes.dex */
    public class C5384a extends AbstractC5445c<SheetFolderList> {
        C5384a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            CreateSheetDialog.this.f20798e.setEmptyView(C1444i.m7369b(CreateSheetDialog.this.f20795b, CreateSheetDialog.this.f20796c));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(SheetFolderList sheetFolderList) {
            if (sheetFolderList.getList().isEmpty()) {
                CreateSheetDialog.this.f20797d.setVisibility(0);
            } else {
                CreateSheetDialog.this.f20798e.setNewData(sheetFolderList.getList());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$b */
    /* loaded from: classes.dex */
    public class C5385b extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ SheetFolder f20806d;

        /* renamed from: e */
        final /* synthetic */ BaseQuickAdapter f20807e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5385b(Activity activity, boolean z, SheetFolder sheetFolder, BaseQuickAdapter baseQuickAdapter) {
            super(activity, z);
            this.f20806d = sheetFolder;
            this.f20807e = baseQuickAdapter;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            CreateSheetDialog.this.setCancelable(true);
            if (!CreateSheetDialog.this.isDetached()) {
                C1465z.m7463e(ApplicationC5319b.f20658h, CreateSheetDialog.this.getString(R.string.collect_success));
            }
            C7759c.m32683c().mo26425l(new C5357l(Integer.parseInt(CreateSheetDialog.this.f20794a)));
            SheetFolder sheetFolder = this.f20806d;
            sheetFolder.setVideo_num(sheetFolder.getVideo_num() + 1);
            this.f20807e.notifyDataSetChanged();
            CreateSheetDialog.this.f20803j = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$c */
    /* loaded from: classes.dex */
    public class C5386c extends AbstractC5445c<SheetFolder> {
        C5386c(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(SheetFolder sheetFolder) {
            C1465z.m7463e(ApplicationC5319b.f20658h, "创建成功");
            C3369l.m15453c(CreateSheetDialog.this.f20799f);
            CreateSheetDialog.this.f20800g.setVisibility(8);
            CreateSheetDialog.this.f20799f.setText("");
            if (CreateSheetDialog.this.f20801h) {
                CreateSheetDialog.this.m24007U();
                return;
            }
            if (CreateSheetDialog.this.f20802i != null) {
                CreateSheetDialog.this.f20802i.mo20890a(sheetFolder);
            }
            CreateSheetDialog.this.dismiss();
        }
    }

    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$d */
    /* loaded from: classes.dex */
    public interface AbstractC5387d {
        /* renamed from: a */
        void mo20890a(SheetFolder sheetFolder);
    }

    public CreateSheetDialog(Activity activity) {
        this.f20795b = activity;
    }

    public CreateSheetDialog(Activity activity, String str, boolean z) {
        this.f20795b = activity;
        this.f20794a = str;
        this.f20801h = z;
    }

    /* renamed from: T */
    private void m24006T() {
        if (TextUtils.isEmpty(this.f20799f.getText().toString())) {
            C1465z.m7463e(ApplicationC5319b.f20658h, "请输入文件夹标题");
        } else if (this.f20799f.getText().toString().trim().length() < 2) {
            C1465z.m7463e(ApplicationC5319b.f20658h, "文件夹名长度为2-12字符");
        } else {
            C5456i.m24297b().mo21052o(this.f20799f.getText().toString().trim()).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20795b)).mo24598d(new C5386c(this.f20795b, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m24007U() {
        C5456i.m24297b().mo21074z().mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20795b)).mo24598d(new C5384a(this.f20795b, false));
    }

    /* renamed from: V */
    private void m24008V() {
        this.f20796c = (RecyclerView) findViewById(R.id.recyclerView);
        this.f20797d = findViewById(R.id.emptyView);
        View findViewById = findViewById(R.id.iv_cancel);
        this.f20804k = findViewById(R.id.tvCreate);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.f20800g = findViewById(R.id.ll_notice);
        this.f20799f = (EditText) findViewById(R.id.et_title);
        this.f20798e = new SheetFolderAdapter(R.layout.item_folder);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f20795b);
        this.f20798e = new SheetFolderAdapter(R.layout.item_folder);
        this.f20796c.setLayoutManager(linearLayoutManager);
        this.f20796c.setAdapter(this.f20798e);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.mo20883X(view);
            }
        });
        this.f20804k.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.mo20884Z(view);
            }
        });
        ((TextView) findViewById(R.id.bt_create)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.mo20885b0(view);
            }
        });
        if (this.f20801h) {
            textView.setText(R.string.select_folder);
        } else {
            textView.setText(R.string.create_folder);
            this.f20800g.setVisibility(0);
        }
        this.f20798e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.dialog.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CreateSheetDialog.this.mo20886d0(baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public /* synthetic */ void mo20883X(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public /* synthetic */ void mo20884Z(View view) {
        this.f20800g.setVisibility(0);
        view.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public /* synthetic */ void mo20885b0(View view) {
        if (C3323f.m15249a()) {
            m24006T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public /* synthetic */ void mo20886d0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        setCancelable(false);
        SheetFolder sheetFolder = (SheetFolder) baseQuickAdapter.getItem(i);
        if (!this.f20803j) {
            C5456i.m24297b().mo20993H0(this.f20794a, sheetFolder.getId()).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20795b)).mo24598d(new C5385b(this.f20795b, true, sheetFolder, baseQuickAdapter));
        } else {
            C1465z.m7463e(ApplicationC5319b.f20658h, "该影片已收藏");
        }
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    /* renamed from: e0 */
    public void mo20887e0(AbstractC5387d abstractC5387d) {
        this.f20802i = abstractC5387d;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.friend_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_mv_des;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C5062h.m22687r0(this).mo18432E();
        m24008V();
        if (this.f20801h) {
            m24007U();
            return;
        }
        this.f20804k.setVisibility(8);
        C3369l.m15454d(this.f20799f);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = displayMetrics.widthPixels;
        attributes.height = (displayMetrics.heightPixels / 2) + 150;
        attributes.gravity |= 80;
        window.setAttributes(attributes);
    }
}
