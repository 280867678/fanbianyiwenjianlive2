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
import com.limit.cache.p340h.C5534k;
import com.p481cw.p482x173d658.R;
import java.util.Objects;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class BottomStarInfoDialog extends BottomSheetDialogFragment {

    /* renamed from: b */
    public static final C5407a f22929b = new C5407a(null);

    /* renamed from: c */
    private StarDetailData f22930c;

    /* renamed from: com.limit.cache.dialog.BottomStarInfoDialog$a */
    /* loaded from: classes.dex */
    public static final class C5407a {
        private C5407a() {
        }

        public /* synthetic */ C5407a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final BottomStarInfoDialog m7370a(StarDetailData starDetailData) {
            BottomStarInfoDialog bottomStarInfoDialog = new BottomStarInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("info", starDetailData);
            C7145r c7145r = C7145r.f29143a;
            bottomStarInfoDialog.setArguments(bundle);
            return bottomStarInfoDialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m7372O(View view) {
        ViewParent parent = view.getParent();
        Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.AbstractC0422c m24767f = ((CoordinatorLayout.C0425f) layoutParams).m24767f();
        Objects.requireNonNull(m24767f, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
        ((BottomSheetBehavior) m24767f).m10227m0(view.getMeasuredHeight());
        view2.setBackgroundColor(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m7371P(BottomStarInfoDialog bottomStarInfoDialog, View view) {
        C7261l.m1863e(bottomStarInfoDialog, "this$0");
        bottomStarInfoDialog.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f22930c = arguments == null ? null : (StarDetailData) arguments.getParcelable("info");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_star_info, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            View findViewById = dialog.findViewById(R.id.design_bottom_sheet);
            C7261l.m1864d(findViewById, "dialog.findViewById(R.id.design_bottom_sheet)");
            findViewById.getLayoutParams().height = -1;
        }
        final View view = getView();
        if (view == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.limit.cache.dialog.b
            @Override // java.lang.Runnable
            public final void run() {
                BottomStarInfoDialog.m7372O(view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        ((ImageButton) view.findViewById(R$id.btnPopClose)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomStarInfoDialog.m7371P(BottomStarInfoDialog.this, view2);
            }
        });
        StarDetailData starDetailData = this.f22930c;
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
        textView3.setText(C5534k.m6979l(C7261l.m1857k(context == null ? null : C5534k.m6986e(context, "经历："), starDetailData.getDetail())));
    }
}
