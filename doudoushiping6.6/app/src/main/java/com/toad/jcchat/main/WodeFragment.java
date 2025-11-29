package com.toad.jcchat.main;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.MainActivity;
import java.util.ArrayList;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;

/* loaded from: classes5.dex */
public class WodeFragment extends Fragment {

    /* renamed from: a */
    LinearLayout f47671a;

    /* renamed from: b */
    LinearLayout f47672b;

    /* renamed from: c */
    LinearLayout f47673c;

    /* renamed from: d */
    TextView f47674d;

    /* renamed from: e */
    TextView f47675e;

    /* renamed from: f */
    ImageView f47676f;

    /* renamed from: g */
    RelativeLayout f47677g;

    /* renamed from: a */
    public static WodeFragment m25774a() {
        WodeFragment wodeFragment = new WodeFragment();
        wodeFragment.setArguments(new Bundle());
        return wodeFragment;
    }

    /* renamed from: b */
    public void m25773b() {
        this.f47674d.setText(JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
        TextView textView = this.f47675e;
        textView.setText("ID：" + JCCoreInterface.getInstance().getJcCoreUserData().getId());
        RequestManager with = Glide.with(this);
        with.load("" + JCCoreInterface.getInstance().getJcCoreUserData().getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(this.f47676f);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C13465R.C13469layout.jcchat_main_wode, viewGroup, false);
        RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(C13465R.C13468id.layout_personset);
        this.f47677g = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.WodeFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity mainActivity = (MainActivity) WodeFragment.this.getActivity();
                if (mainActivity != null && !mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
                    mainActivity.m26113a();
                }
            }
        });
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(C13465R.C13468id.layout_notificationoice);
        this.f47672b = linearLayout;
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.WodeFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity mainActivity = (MainActivity) WodeFragment.this.getActivity();
                if (mainActivity != null && !mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
                    mainActivity.m26102h();
                }
            }
        });
        this.f47671a = (LinearLayout) inflate.findViewById(C13465R.C13468id.layout_powerset);
        if (JCCoreInterface.getInstance().getJcAppConfigData().getOpenFriend() != 1) {
            this.f47671a.setVisibility(8);
        } else {
            this.f47671a.setVisibility(0);
        }
        this.f47671a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.WodeFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity mainActivity = (MainActivity) WodeFragment.this.getActivity();
                if (mainActivity != null && !mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
                    mainActivity.m26110b();
                }
            }
        });
        ImageView imageView = (ImageView) inflate.findViewById(C13465R.C13468id.iv_logo);
        this.f47676f = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.WodeFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity mainActivity = (MainActivity) WodeFragment.this.getActivity();
                if (mainActivity != null && !mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
                    String logo = JCCoreInterface.getInstance().getJcCoreUserData().getLogo();
                    ArrayList<Object> arrayList = new ArrayList<>();
                    boolean isNull = JCCoreHttpInterface.isNull(logo);
                    Object obj = logo;
                    if (isNull) {
                        obj = Integer.valueOf(C13465R.C13467drawable.jcchat_photo_right_circle);
                    }
                    arrayList.add(obj);
                    WodeFragment.this.startActivity(new BGAPhotoPreviewActivity.IntentBuilder(mainActivity).previewPhotosMulti(arrayList).build());
                }
            }
        });
        this.f47674d = (TextView) inflate.findViewById(C13465R.C13468id.tv_nickname);
        this.f47675e = (TextView) inflate.findViewById(C13465R.C13468id.tv_name);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(C13465R.C13468id.layout_cleancache);
        this.f47673c = linearLayout2;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.main.WodeFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MainActivity mainActivity = (MainActivity) WodeFragment.this.getActivity();
                if (mainActivity != null && !mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
                    mainActivity.m26103g();
                }
            }
        });
        m25773b();
        return inflate;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (isVisible()) {
            m25773b();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            m25773b();
        }
    }
}
