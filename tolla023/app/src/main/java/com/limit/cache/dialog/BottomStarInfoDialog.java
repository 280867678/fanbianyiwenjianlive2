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
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import java.util.Objects;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class BottomStarInfoDialog extends BottomSheetDialogFragment {

    /* renamed from: b */
    public static final C5507a f23209b = new C5507a(null);

    /* renamed from: c */
    private StarDetailData f23210c;

    /* renamed from: com.limit.cache.dialog.BottomStarInfoDialog$a */
    /* loaded from: classes.dex */
    public static final class C5507a {
        private C5507a() {
        }

        public /* synthetic */ C5507a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final BottomStarInfoDialog m8161a(StarDetailData starDetailData) {
            BottomStarInfoDialog bottomStarInfoDialog = new BottomStarInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("info", starDetailData);
            C7487r c7487r = C7487r.f29901a;
            bottomStarInfoDialog.setArguments(bundle);
            return bottomStarInfoDialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m8163T(View view) {
        ViewParent parent = view.getParent();
        Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.AbstractC0422c m25802f = ((CoordinatorLayout.C0425f) layoutParams).m25802f();
        Objects.requireNonNull(m25802f, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
        ((BottomSheetBehavior) m25802f).m11137m0(view.getMeasuredHeight());
        view2.setBackgroundColor(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m8162U(BottomStarInfoDialog bottomStarInfoDialog, View view) {
        C7603l.m1980e(bottomStarInfoDialog, "this$0");
        bottomStarInfoDialog.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f23210c = arguments == null ? null : (StarDetailData) arguments.getParcelable("info");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_star_info, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            View findViewById = dialog.findViewById(R.id.design_bottom_sheet);
            C7603l.m1981d(findViewById, "dialog.findViewById(R.id.design_bottom_sheet)");
            findViewById.getLayoutParams().height = -1;
        }
        final View view = getView();
        if (view == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.limit.cache.dialog.b
            @Override // java.lang.Runnable
            public final void run() {
                BottomStarInfoDialog.m8163T(view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        ((ImageButton) view.findViewById(R$id.btnPopClose)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomStarInfoDialog.m8162U(BottomStarInfoDialog.this, view2);
            }
        });
        StarDetailData starDetailData = this.f23210c;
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
        textView3.setText(C5677p.m7634l(C7603l.m1974k(context == null ? null : C5677p.m7641e(context, "经历："), starDetailData.getDetail())));
    }
}
