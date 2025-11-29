package com.limit.cache.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.limit.cache.R$id;
import com.limit.cache.bean.StarDetailData;
import com.limit.cache.p341h.C5508k;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.Objects;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class BottomStarInfoDialog extends BottomSheetDialogFragment {

    /* renamed from: b */
    public static final C5382a f20776b = new C5382a(null);

    /* renamed from: c */
    private StarDetailData f20777c;

    /* renamed from: com.limit.cache.dialog.BottomStarInfoDialog$a */
    /* loaded from: classes.dex */
    public static final class C5382a {
        private C5382a() {
        }

        public /* synthetic */ C5382a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final BottomStarInfoDialog mo20878a(StarDetailData starDetailData) {
            BottomStarInfoDialog bottomStarInfoDialog = new BottomStarInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("info", starDetailData);
            C7118r c7118r = C7118r.f26294a;
            bottomStarInfoDialog.setArguments(bundle);
            return bottomStarInfoDialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m23973O(View view) {
        ViewParent parent = view.getParent();
        Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.AbstractC0411c mo2581f = ((CoordinatorLayout.C0414f) layoutParams).mo2581f();
        Objects.requireNonNull(mo2581f, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
        ((BottomSheetBehavior) mo2581f).mo16469m0(view.getMeasuredHeight());
        view2.setBackgroundColor(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m23974P(BottomStarInfoDialog bottomStarInfoDialog, View view) {
        C7234l.m30617e(bottomStarInfoDialog, "this$0");
        bottomStarInfoDialog.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f20777c = arguments == null ? null : (StarDetailData) arguments.getParcelable("info");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_star_info, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            View findViewById = dialog.findViewById(R.id.design_bottom_sheet);
            C7234l.m30616d(findViewById, "dialog.findViewById(R.id.design_bottom_sheet)");
            findViewById.getLayoutParams().height = -1;
        }
        final View view = getView();
        if (view == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.limit.cache.dialog.b
            @Override // java.lang.Runnable
            public final void run() {
                BottomStarInfoDialog.m23973O(view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        ((ImageButton) view.findViewById(R$id.btnPopClose)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomStarInfoDialog.m23974P(BottomStarInfoDialog.this, view2);
            }
        });
        StarDetailData starDetailData = this.f20777c;
        if (starDetailData == null) {
            return;
        }
        ((TextView) view.findViewById(R$id.tvPopName)).setText(starDetailData.getUname());
        TextView textView = (TextView) view.findViewById(R$id.tvCountry);
        String country = starDetailData.getCountry();
        String str = "未知";
        if (country == null) {
            country = str;
        }
        textView.setText(country);
        ((TextView) view.findViewById(R$id.tvHeight)).setText(starDetailData.getHeight() + "厘米");
        ((TextView) view.findViewById(R$id.tvBwh)).setText(starDetailData.getBwh());
        TextView textView2 = (TextView) view.findViewById(R$id.tvCupSize);
        String boobs = starDetailData.getBoobs();
        if (boobs != null) {
            str = boobs;
        }
        textView2.setText(str);
        ((TextView) view.findViewById(R$id.tvJob)).setText(starDetailData.getJob());
        TextView textView3 = (TextView) view.findViewById(R$id.tvLife);
        Context context = getContext();
        textView3.setText(C5508k.m24462l(C7234l.m30623k(context == null ? null : C5508k.m24455e(context, "经历："), starDetailData.getDetail())));
    }
}
