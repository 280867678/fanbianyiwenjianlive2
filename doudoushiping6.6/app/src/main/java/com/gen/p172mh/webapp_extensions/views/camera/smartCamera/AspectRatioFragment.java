package com.gen.p172mh.webapp_extensions.views.camera.smartCamera;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.DialogFragment;
import android.support.p022v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Set;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment */
/* loaded from: classes4.dex */
public class AspectRatioFragment extends DialogFragment {

    /* renamed from: a */
    private AbstractC5535b f16102a;

    /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5535b {
        /* renamed from: a */
        void mo51965a(@AbstractC0208af AspectRatio aspectRatio);
    }

    /* renamed from: a */
    public static AspectRatioFragment m51967a(Set<AspectRatio> set, AspectRatio aspectRatio) {
        AspectRatioFragment aspectRatioFragment = new AspectRatioFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("aspect_ratios", (Parcelable[]) set.toArray(new AspectRatio[set.size()]));
        bundle.putParcelable("current_aspect_ratio", aspectRatio);
        aspectRatioFragment.setArguments(bundle);
        return aspectRatioFragment;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f16102a = (AbstractC5535b) context;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onDetach() {
        this.f16102a = null;
        super.onDetach();
    }

    @Override // android.support.p019v4.app.DialogFragment
    @AbstractC0208af
    public Dialog onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        final AspectRatio[] aspectRatioArr = (AspectRatio[]) arguments.getParcelableArray("aspect_ratios");
        if (aspectRatioArr != null) {
            Arrays.sort(aspectRatioArr);
            return new AlertDialog.Builder(getActivity()).setAdapter(new C5533a(aspectRatioArr, (AspectRatio) arguments.getParcelable("current_aspect_ratio")), new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AspectRatioFragment.this.f16102a.mo51965a(aspectRatioArr[i]);
                }
            }).create();
        }
        throw new RuntimeException("No ratios");
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment$a */
    /* loaded from: classes4.dex */
    private static class C5533a extends BaseAdapter {

        /* renamed from: a */
        private final AspectRatio[] f16105a;

        /* renamed from: b */
        private final AspectRatio f16106b;

        C5533a(AspectRatio[] aspectRatioArr, AspectRatio aspectRatio) {
            this.f16105a = aspectRatioArr;
            this.f16106b = aspectRatio;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f16105a.length;
        }

        /* renamed from: a */
        public AspectRatio getItem(int i) {
            return this.f16105a[i];
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return getItem(i).hashCode();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            C5534a aVar;
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(17367043, viewGroup, false);
                aVar = new C5534a();
                aVar.f16107a = (TextView) view.findViewById(16908308);
                view.setTag(aVar);
            } else {
                aVar = (C5534a) view.getTag();
            }
            AspectRatio a = getItem(i);
            StringBuilder sb = new StringBuilder(a.toString());
            if (a.equals(this.f16106b)) {
                sb.append(" *");
            }
            aVar.f16107a.setText(sb);
            return view;
        }

        /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment$a$a */
        /* loaded from: classes4.dex */
        private static class C5534a {

            /* renamed from: a */
            TextView f16107a;

            private C5534a() {
            }
        }
    }
}
