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
import com.basics.frame.widget.C3341f;
import com.blankj.utilcode.util.C3387l;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.C5087h;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.SheetFolderAdapter;
import com.limit.cache.bean.SheetFolder;
import com.limit.cache.bean.SheetFolderList;
import com.limit.cache.p336d.C5382l;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;

/* loaded from: classes.dex */
public class CreateSheetDialog extends AbsDialogFragment {

    /* renamed from: a */
    private String f22947a;

    /* renamed from: b */
    private Activity f22948b;

    /* renamed from: c */
    private RecyclerView f22949c;

    /* renamed from: d */
    private View f22950d;

    /* renamed from: e */
    private SheetFolderAdapter f22951e;

    /* renamed from: f */
    private EditText f22952f;

    /* renamed from: g */
    private View f22953g;

    /* renamed from: h */
    private boolean f22954h;

    /* renamed from: i */
    private AbstractC5412d f22955i;

    /* renamed from: j */
    private boolean f22956j;

    /* renamed from: k */
    private View f22957k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$a */
    /* loaded from: classes.dex */
    public class C5409a extends AbstractC5471c<SheetFolderList> {
        C5409a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            CreateSheetDialog.this.f22951e.setEmptyView(C1462i.m20671b(CreateSheetDialog.this.f22948b, CreateSheetDialog.this.f22949c));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SheetFolderList sheetFolderList) {
            if (sheetFolderList.getList().isEmpty()) {
                CreateSheetDialog.this.f22950d.setVisibility(0);
            } else {
                CreateSheetDialog.this.f22951e.setNewData(sheetFolderList.getList());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$b */
    /* loaded from: classes.dex */
    public class C5410b extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ SheetFolder f22959d;

        /* renamed from: e */
        final /* synthetic */ BaseQuickAdapter f22960e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5410b(Activity activity, boolean z, SheetFolder sheetFolder, BaseQuickAdapter baseQuickAdapter) {
            super(activity, z);
            this.f22959d = sheetFolder;
            this.f22960e = baseQuickAdapter;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            CreateSheetDialog.this.setCancelable(true);
            if (!CreateSheetDialog.this.isDetached()) {
                C1483z.m20581e(ApplicationC5344b.f22811h, CreateSheetDialog.this.getString(R.string.collect_success));
            }
            C7786c.m177c().m168l(new C5382l(Integer.parseInt(CreateSheetDialog.this.f22947a)));
            SheetFolder sheetFolder = this.f22959d;
            sheetFolder.setVideo_num(sheetFolder.getVideo_num() + 1);
            this.f22960e.notifyDataSetChanged();
            CreateSheetDialog.this.f22956j = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$c */
    /* loaded from: classes.dex */
    public class C5411c extends AbstractC5471c<SheetFolder> {
        C5411c(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(SheetFolder sheetFolder) {
            C1483z.m20581e(ApplicationC5344b.f22811h, "创建成功");
            C3387l.m14371c(CreateSheetDialog.this.f22952f);
            CreateSheetDialog.this.f22953g.setVisibility(8);
            CreateSheetDialog.this.f22952f.setText("");
            if (CreateSheetDialog.this.f22954h) {
                CreateSheetDialog.this.m7343U();
                return;
            }
            if (CreateSheetDialog.this.f22955i != null) {
                CreateSheetDialog.this.f22955i.mo5709a(sheetFolder);
            }
            CreateSheetDialog.this.dismiss();
        }
    }

    /* renamed from: com.limit.cache.dialog.CreateSheetDialog$d */
    /* loaded from: classes.dex */
    public interface AbstractC5412d {
        /* renamed from: a */
        void mo5709a(SheetFolder sheetFolder);
    }

    public CreateSheetDialog(Activity activity) {
        this.f22948b = activity;
    }

    public CreateSheetDialog(Activity activity, String str, boolean z) {
        this.f22948b = activity;
        this.f22947a = str;
        this.f22954h = z;
    }

    /* renamed from: T */
    private void m7344T() {
        if (TextUtils.isEmpty(this.f22952f.getText().toString())) {
            C1483z.m20581e(ApplicationC5344b.f22811h, "请输入文件夹标题");
        } else if (this.f22952f.getText().toString().trim().length() < 2) {
            C1483z.m20581e(ApplicationC5344b.f22811h, "文件夹名长度为2-12字符");
        } else {
            C5482i.m7101b().m7139o(this.f22952f.getText().toString().trim()).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22948b)).mo2376d(new C5411c(this.f22948b, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m7343U() {
        C5482i.m7101b().m7117z().m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22948b)).mo2376d(new C5409a(this.f22948b, false));
    }

    /* renamed from: V */
    private void m7342V() {
        this.f22949c = (RecyclerView) findViewById(R.id.recyclerView);
        this.f22950d = findViewById(R.id.emptyView);
        View findViewById = findViewById(R.id.iv_cancel);
        this.f22957k = findViewById(R.id.tvCreate);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.f22953g = findViewById(R.id.ll_notice);
        this.f22952f = (EditText) findViewById(R.id.et_title);
        this.f22951e = new SheetFolderAdapter(R.layout.item_folder);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f22948b);
        this.f22951e = new SheetFolderAdapter(R.layout.item_folder);
        this.f22949c.setLayoutManager(linearLayoutManager);
        this.f22949c.setAdapter(this.f22951e);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.m7340X(view);
            }
        });
        this.f22957k.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.m7338Z(view);
            }
        });
        ((TextView) findViewById(R.id.bt_create)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateSheetDialog.this.m7336b0(view);
            }
        });
        if (this.f22954h) {
            textView.setText(R.string.select_folder);
        } else {
            textView.setText(R.string.create_folder);
            this.f22953g.setVisibility(0);
        }
        this.f22951e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.dialog.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CreateSheetDialog.this.m7334d0(baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public /* synthetic */ void m7340X(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public /* synthetic */ void m7338Z(View view) {
        this.f22953g.setVisibility(0);
        view.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public /* synthetic */ void m7336b0(View view) {
        if (C3341f.m14558a()) {
            m7344T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public /* synthetic */ void m7334d0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        setCancelable(false);
        SheetFolder sheetFolder = (SheetFolder) baseQuickAdapter.getItem(i);
        if (!this.f22956j) {
            C5482i.m7101b().m7198H0(this.f22947a, sheetFolder.getId()).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22948b)).mo2376d(new C5410b(this.f22948b, true, sheetFolder, baseQuickAdapter));
        } else {
            C1483z.m20581e(ApplicationC5344b.f22811h, "该影片已收藏");
        }
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    /* renamed from: e0 */
    public void m7333e0(AbstractC5412d abstractC5412d) {
        this.f22955i = abstractC5412d;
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
        C5087h.m8389r0(this).m8445E();
        m7342V();
        if (this.f22954h) {
            m7343U();
            return;
        }
        this.f22957k.setVisibility(8);
        C3387l.m14370d(this.f22952f);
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
