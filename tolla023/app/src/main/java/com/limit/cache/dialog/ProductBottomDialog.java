package com.limit.cache.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.bottomsheet.DialogC4792a;
import com.p490wr.p491xf0493707.R;

/* loaded from: classes.dex */
public class ProductBottomDialog extends BottomSheetDialogFragment {

    /* renamed from: b */
    private String f23296b;

    /* renamed from: com.limit.cache.dialog.ProductBottomDialog$a */
    /* loaded from: classes.dex */
    class RunnableC5526a implements Runnable {
        RunnableC5526a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = (View) ProductBottomDialog.this.getView().getParent();
            ((BottomSheetBehavior) ((CoordinatorLayout.C0425f) view.getLayoutParams()).m25802f()).m11137m0(ProductBottomDialog.this.getView().getMeasuredHeight());
            view.setBackgroundColor(-1);
        }
    }

    /* renamed from: Q */
    public static ProductBottomDialog m8055Q(String str) {
        ProductBottomDialog productBottomDialog = new ProductBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString("content", str);
        productBottomDialog.setArguments(bundle);
        return productBottomDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public /* synthetic */ void m8053T(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23296b = getArguments().getString("content");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_product_info, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ((FrameLayout) ((DialogC4792a) getDialog()).m27345a().mo27395i(R.id.design_bottom_sheet)).getLayoutParams().height = -1;
        getView().post(new RunnableC5526a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.btnPopClose).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ProductBottomDialog.this.m8053T(view2);
            }
        });
        ((TextView) view.findViewById(R.id.tv_content)).setText(this.f23296b);
    }
}
