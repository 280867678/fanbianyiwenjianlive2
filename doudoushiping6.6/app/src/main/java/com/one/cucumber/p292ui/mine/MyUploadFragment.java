package com.one.cucumber.p292ui.mine;

import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.UploadInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.UploadEditEvent;
import com.one.cucumber.entity.event.VideoUploadEvent;
import com.one.cucumber.p282e.p284b.C8945d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10724x;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.mine.MyUploadFragment */
/* loaded from: classes4.dex */
public class MyUploadFragment extends BaseFragment {

    /* renamed from: a */
    private SlidingTabLayout f33220a;

    /* renamed from: b */
    private ViewPager f33221b;

    /* renamed from: c */
    private TextView f33222c;

    /* renamed from: d */
    private View f33223d;

    /* renamed from: e */
    private TextView f33224e;

    /* renamed from: f */
    private TextView f33225f;

    /* renamed from: g */
    private TextView f33226g;

    /* renamed from: h */
    private TextView f33227h;

    /* renamed from: i */
    private ProgressBar f33228i;

    /* renamed from: a */
    public static MyUploadFragment m38869a() {
        return new MyUploadFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        final String[] strArr = {"长视频", "短视频", "GIF", "短文", "图文"};
        UploadListFragment a = UploadListFragment.m38791a(1, false);
        UploadListFragment a2 = UploadListFragment.m38792a(3);
        UploadListFragment a3 = UploadListFragment.m38792a(2);
        UploadListFragment a4 = UploadListFragment.m38792a(7);
        UploadListFragment a5 = UploadListFragment.m38792a(6);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(a);
        arrayList.add(a2);
        arrayList.add(a3);
        arrayList.add(a4);
        arrayList.add(a5);
        this.f33221b.setAdapter(new FragmentPagerAdapter(getChildFragmentManager()) { // from class: com.one.cucumber.ui.mine.MyUploadFragment.1
            @Override // android.support.p019v4.app.FragmentPagerAdapter
            public Fragment getItem(int i) {
                return (Fragment) arrayList.get(i);
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public int getCount() {
                return strArr.length;
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public CharSequence getPageTitle(int i) {
                return strArr[i];
            }
        });
        this.f33220a.setViewPager(this.f33221b);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_my_upload;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        m38867b();
        super.onResume();
        getView().setFocusableInTouchMode(true);
        getView().requestFocus();
        getView().setOnKeyListener(new View.OnKeyListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$MyUploadFragment$obB3HJ6Gir_XelzqKXdmv8GNEck
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                boolean a;
                a = MyUploadFragment.this.m38868a(view, i, keyEvent);
                return a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ boolean m38868a(View view, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1 || !UploadEditEvent.isEdit) {
            return false;
        }
        m38866c();
        return true;
    }

    public void onEventMainThread(VideoUploadEvent videoUploadEvent) {
        switch (videoUploadEvent.what) {
            case 1001:
            case 1005:
                UploadInfo uploadInfo = (UploadInfo) videoUploadEvent.obj;
                float currentProgress = uploadInfo.getCurrentProgress();
                this.f33228i.setProgress((int) currentProgress);
                this.f33227h.setText(String.format("%s%%", C10724x.m35998a(Double.valueOf(currentProgress))));
                this.f33225f.setText(TextUtils.isEmpty(uploadInfo.getTitle()) ? uploadInfo.getInfo() : uploadInfo.getTitle());
                int status = uploadInfo.getStatus();
                if (status == 1) {
                    this.f33226g.setText(C8607R.string.uploading);
                    return;
                } else if (status == 2) {
                    this.f33226g.setText(C8607R.string.stopping);
                    return;
                } else if (status == 3) {
                    this.f33226g.setText(C8607R.string.upload_fail);
                    return;
                } else if (status == 4) {
                    this.f33226g.setText(C8607R.string.waiting_upload);
                    return;
                } else {
                    return;
                }
            case 1002:
            default:
                return;
            case 1003:
            case 1004:
                m38867b();
                return;
        }
    }

    /* renamed from: b */
    private void m38867b() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || l.getState() != 3) {
            ArrayList<UploadInfo> b = C8945d.m41275b();
            this.f33224e.setText(String.valueOf(b.size()));
            if (b.size() > 0) {
                UploadInfo uploadInfo = null;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= b.size()) {
                        break;
                    }
                    UploadInfo uploadInfo2 = b.get(i2);
                    if (uploadInfo2.getStatus() == 1) {
                        uploadInfo = uploadInfo2;
                        break;
                    }
                    i2++;
                }
                if (uploadInfo == null) {
                    uploadInfo = b.get(0);
                }
                if (uploadInfo != null) {
                    this.f33223d.setVisibility(0);
                    UploadInfo uploadInfo3 = b.get(0);
                    float currentProgress = uploadInfo3.getCurrentProgress();
                    this.f33228i.setProgress((int) currentProgress);
                    this.f33227h.setText(String.format("%s%%", C10724x.m35998a(Double.valueOf(currentProgress))));
                    TextView textView = this.f33227h;
                    if (uploadInfo3.getStatus() != 1) {
                        i = 4;
                    }
                    textView.setVisibility(i);
                    this.f33225f.setText(TextUtils.isEmpty(uploadInfo3.getTitle()) ? uploadInfo3.getInfo() : uploadInfo3.getTitle());
                    int status = uploadInfo3.getStatus();
                    if (status == 1) {
                        this.f33226g.setText(C8607R.string.uploading);
                    } else if (status == 2) {
                        this.f33226g.setText(C8607R.string.stopping);
                    } else if (status == 3) {
                        this.f33226g.setText(C8607R.string.upload_fail);
                    } else if (status == 4) {
                        this.f33226g.setText(C8607R.string.waiting_upload);
                    }
                }
            } else {
                this.f33223d.setVisibility(8);
            }
        } else {
            this.f33223d.setVisibility(8);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_edit, C8607R.C8610id.tv_select_all, C8607R.C8610id.tv_delete, C8607R.C8610id.rl_upload);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33220a = (SlidingTabLayout) findViewById(C8607R.C8610id.tab_layout);
        this.f33221b = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f33222c = (TextView) findViewById(C8607R.C8610id.tv_edit);
        this.f33223d = findViewById(C8607R.C8610id.rl_upload);
        this.f33224e = (TextView) findViewById(C8607R.C8610id.tv_upload_count);
        this.f33225f = (TextView) findViewById(C8607R.C8610id.tv_head_title);
        this.f33226g = (TextView) findViewById(C8607R.C8610id.tv_upload_status);
        this.f33227h = (TextView) findViewById(C8607R.C8610id.tv_progress);
        this.f33228i = (ProgressBar) findViewById(C8607R.C8610id.progressbar);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            getActivity().finish();
        } else if (id == C8607R.C8610id.tv_edit) {
            m38866c();
        } else if (id == C8607R.C8610id.rl_upload) {
            C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30155d);
            UploadVideoActivity.m38752a(getActivity(), (UploadInfo) null);
        }
    }

    /* renamed from: c */
    private void m38866c() {
        UploadEditEvent.isEdit = !UploadEditEvent.isEdit;
        this.f33222c.setText(UploadEditEvent.isEdit ? C8607R.string.txt_complete : C8607R.string.txt_edit);
        EventBus.getDefault().post(UploadEditEvent.newInstance(1));
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        UploadEditEvent.release();
    }
}
