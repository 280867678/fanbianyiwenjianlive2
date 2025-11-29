package com.one.cucumber.p292ui.mine;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.UploadAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.UploadBean;
import com.one.cucumber.entity.event.UploadEditEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.GridItemDecoration;
import com.tomatolive.library.http.RequestParams;
import com.xiaomi.mipush.sdk.C16737c;
import de.greenrobot.event.EventBus;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.UploadListFragment */
/* loaded from: classes4.dex */
public class UploadListFragment extends BaseRecyclerViewFragment implements BaseQuickAdapter.OnItemClickListener {

    /* renamed from: a */
    private static final String f33304a = "lazy";

    /* renamed from: b */
    private boolean f33305b;

    /* renamed from: c */
    private boolean f33306c = true;

    /* renamed from: d */
    private int f33307d;

    /* renamed from: e */
    private UploadAdapter f33308e;

    /* renamed from: f */
    private Gloading.Holder f33309f;

    /* renamed from: g */
    private boolean f33310g;

    /* renamed from: h */
    private LinearLayout f33311h;

    /* renamed from: i */
    private TextView f33312i;

    /* renamed from: j */
    private TextView f33313j;

    /* renamed from: h */
    static /* synthetic */ int m38779h(UploadListFragment uploadListFragment) {
        int i = uploadListFragment.pageNo;
        uploadListFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: a */
    public static UploadListFragment m38791a(int i, boolean z) {
        UploadListFragment uploadListFragment = new UploadListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putBoolean(f33304a, z);
        uploadListFragment.setArguments(bundle);
        return uploadListFragment;
    }

    /* renamed from: a */
    public static UploadListFragment m38792a(int i) {
        UploadListFragment uploadListFragment = new UploadListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putBoolean(f33304a, true);
        uploadListFragment.setArguments(bundle);
        return uploadListFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f33307d = arguments.getInt("type", -1);
            this.f33305b = arguments.getBoolean(f33304a);
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.root == null) {
            this.root = super.onCreateView(layoutInflater, viewGroup, bundle);
            this.f33309f = Gloading.getDefault().wrap(this.root).withRetry(new Runnable() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UploadListFragment$E9I32I-DkLNOZUAIrMx4aPklqMo
                @Override // java.lang.Runnable
                public final void run() {
                    UploadListFragment.this.m38786b();
                }
            });
            initView();
            if (!this.f33305b) {
                this.refreshLayout.mo33349h();
            }
        }
        return this.f33309f.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m38786b() {
        C10680c.m36343a((Activity) getActivity(), (Fragment) this);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (this.f33306c && this.f33305b) {
            this.refreshLayout.mo33349h();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.pageSize = 18;
        this.f33308e = new UploadAdapter(getActivity());
        this.recyclerView.setAdapter(this.f33308e);
        int i = 0;
        this.recyclerView.setLayoutManager(this.f33307d == 3 ? new GridLayoutManager(getContext(), 3) : new LinearLayoutManager(getContext(), 1, false));
        if (this.f33307d != 3) {
            this.recyclerView.addItemDecoration(new GridItemDecoration.C10933a(this.mContext).m35328d(C8607R.dimen.dimen_10).m35329c(C8607R.dimen.dimen_1).m35333a(C8607R.color.dd_page_bg).m35332a(true).m35335a());
        }
        this.f33308e.setOnItemClickListener(this);
        LinearLayout linearLayout = this.f33311h;
        if (!UploadEditEvent.isEdit) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    public void onEventMainThread(UploadEditEvent uploadEditEvent) {
        int action = uploadEditEvent.getAction();
        if (action == 1) {
            List<T> data = this.f33308e.getData();
            for (int i = 0; i < data.size(); i++) {
                ((UploadBean) data.get(i)).setCheck(false);
                ((UploadBean) data.get(i)).setShowCheck(UploadEditEvent.isEdit);
            }
            this.f33308e.notifyDataSetChanged();
            this.f33311h.setVisibility(UploadEditEvent.isEdit ? 0 : 8);
            if (!UploadEditEvent.isEdit) {
                this.f33310g = false;
                this.f33312i.setText(C8607R.string.txt_check_all);
            }
        } else if (action == 2) {
            int a = this.f33308e.m41720a();
            if (a > 0) {
                this.f33313j.setText(MessageFormat.format("{0}({1})", getString(C8607R.string.txt_delete), Integer.valueOf(a)));
            } else {
                this.f33313j.setText(C8607R.string.txt_delete);
            }
        } else if (action == 3) {
            List<T> data2 = this.f33308e.getData();
            for (int i2 = 0; i2 < data2.size(); i2++) {
                ((UploadBean) data2.get(i2)).setCheck(this.f33310g);
                ((UploadBean) data2.get(i2)).setShowCheck(UploadEditEvent.isEdit);
            }
            this.f33308e.notifyDataSetChanged();
        } else if (action == 4) {
            this.refreshLayout.mo33349h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.pageNo = 1;
        m38793a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m38793a();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_list_upload;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33311h = (LinearLayout) findViewById(C8607R.C8610id.ll_edit);
        this.f33312i = (TextView) findViewById(C8607R.C8610id.tv_select_all);
        this.f33313j = (TextView) findViewById(C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_select_all, C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        UploadBean uploadBean;
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.tv_select_all) {
            this.f33310g = !this.f33310g;
            this.f33308e.m41710a(this.f33310g);
            this.f33312i.setText(this.f33310g ? C8607R.string.txt_cancel_check_all : C8607R.string.txt_check_all);
        } else if (id == C8607R.C8610id.tv_delete) {
            List<T> data = this.f33308e.getData();
            String str = "";
            for (int i = 0; i < data.size(); i++) {
                if (((UploadBean) data.get(i)).isCheck()) {
                    str = str + uploadBean.getId() + C16737c.f52602r;
                }
            }
            m38787a(str);
        }
    }

    /* renamed from: a */
    private void m38793a() {
        this.f33306c = false;
        C8940b.m41306a(C8915i.f29291dA, UploadBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41250a(RequestParams.PAGE_SIZE, Integer.valueOf(this.pageSize)).m41250a("type", Integer.valueOf(this.f33307d)).m41253a(new RequestCallback<UploadBean>() { // from class: com.one.cucumber.ui.mine.UploadListFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UploadBean> baseModel2, boolean z) {
                if (UploadListFragment.this.pageNo == 1) {
                    UploadListFragment.this.refreshLayout.mo33328t(false);
                    UploadListFragment.this.f33308e.getData().clear();
                }
                int size = baseModel2.dataList.size();
                if (UploadListFragment.this.pageNo != 1 || size > 0) {
                    UploadListFragment.this.f33309f.showLoadSuccess();
                } else {
                    UploadListFragment.this.f33309f.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.no_upload_video, C8607R.string.upload);
                }
                if (baseModel2.dataList.size() < UploadListFragment.this.pageSize) {
                    UploadListFragment.this.refreshLayout.mo33355f();
                }
                UploadListFragment.m38779h(UploadListFragment.this);
                if (UploadEditEvent.isEdit) {
                    for (int i = 0; i < baseModel2.dataList.size(); i++) {
                        baseModel2.dataList.get(i).setShowCheck(UploadEditEvent.isEdit);
                        baseModel2.dataList.get(i).setCheck(UploadListFragment.this.f33310g);
                    }
                }
                UploadListFragment.this.f33308e.addData((Collection) baseModel2.dataList);
                if (UploadListFragment.this.f33310g) {
                    List<T> data = UploadListFragment.this.f33308e.getData();
                    int i2 = 0;
                    for (int i3 = 0; i3 < data.size(); i3++) {
                        if (((UploadBean) data.get(i3)).isCheck()) {
                            i2++;
                        }
                    }
                    if (i2 != 0) {
                        EventBus.getDefault().post(UploadEditEvent.newInstance(2));
                    }
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<UploadBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (UploadListFragment.this.f33308e.getData().size() > 0) {
                    UploadListFragment.this.f33309f.showLoadSuccess();
                } else {
                    UploadListFragment.this.f33309f.showNetError(false);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UploadListFragment.this.refreshLayout.mo33366c();
                UploadListFragment.this.refreshLayout.mo33363d();
            }
        });
    }

    /* renamed from: a */
    private void m38787a(String str) {
        if (!TextUtils.isEmpty(str)) {
            C8940b.m41302c(C8915i.f29219bi, String.class).m41250a("id", str).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.UploadListFragment.2
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void before() {
                    super.before();
                    UploadListFragment.this.showWaitingDialog(false);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                    C10650ay.m36472a(C8607R.string.deleted);
                    if (UploadEditEvent.isEdit) {
                        UploadListFragment.this.f33313j.setText(C8607R.string.txt_delete);
                    }
                    UploadListFragment.this.f33310g = false;
                    UploadListFragment.this.f33312i.setText(C8607R.string.txt_check_all);
                    UploadListFragment.this.refreshLayout.mo33349h();
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    C10650ay.m36467a("删除失败");
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    UploadListFragment.this.hideWaitingDialog();
                }
            });
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UploadBean uploadBean = (UploadBean) baseQuickAdapter.getData().get(i);
        C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30156e, "", uploadBean.getId() + uploadBean.getMovName());
        if (uploadBean.getUpState() == 1 || uploadBean.getState() == -1) {
            int state = uploadBean.getState();
            if (state == -1) {
                C10650ay.m36472a(C8607R.string.video_audit_fail_del);
            } else if (state == 0) {
                C10650ay.m36472a(C8607R.string.video_auditing);
            } else if (state != 1) {
                if (state != 2) {
                    C10650ay.m36472a(C8607R.string.video_auditing);
                } else {
                    C10650ay.m36472a(C8607R.string.video_audit_fail);
                }
            } else if (uploadBean.getItemType() == 1001) {
                VideoPlayActivity.m37182a(getActivity(), uploadBean.getMovId());
            } else if (uploadBean.getItemType() == 1002) {
                ArrayList arrayList = new ArrayList();
                MyVideoBean myVideoBean = new MyVideoBean();
                myVideoBean.setUploadIcon(uploadBean.getIcon());
                myVideoBean.setUploadInviteCode(C10633an.m36595a().m36558l().getMyInviteCode());
                myVideoBean.setUploadName(uploadBean.getName());
                myVideoBean.setState(0);
                myVideoBean.setAddress(uploadBean.getAddress());
                myVideoBean.setMovName(uploadBean.getMovName());
                myVideoBean.setCover(uploadBean.getCover());
                myVideoBean.setFavorCnt(uploadBean.getFavorCnt());
                myVideoBean.setCommentCnt(uploadBean.getCommentCnt());
                myVideoBean.setHasFavor(true);
                myVideoBean.setMovDesc(uploadBean.getMovDesc());
                myVideoBean.setMovId(uploadBean.getMovId());
                myVideoBean.setTag(uploadBean.getTag());
                arrayList.add(myVideoBean);
                ShortVideoSecondLevelActivity.m37396a(getActivity(), C10633an.m36595a().m36558l().getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
            } else if (uploadBean.getItemType() == 1003) {
                CommunityDetailActivity.m37706a(getContext(), uploadBean.getSquareId(), 2, m38790a(uploadBean));
            } else if (uploadBean.getItemType() == 1004) {
                if (uploadBean.getResourceType() == 4) {
                    CommunityDetailActivity.m37706a(getContext(), uploadBean.getSquareId(), 4, m38790a(uploadBean));
                } else if (uploadBean.getResourceType() == 5) {
                    CommunityDetailActivity.m37706a(getContext(), uploadBean.getSquareId(), 5, m38790a(uploadBean));
                }
            } else if (uploadBean.getItemType() == 1005) {
                CommunityDetailActivity.m37706a(getContext(), uploadBean.getSquareId(), 3, m38790a(uploadBean));
            } else if (uploadBean.getItemType() == 1006) {
                CommunityDetailActivity.m37706a(getContext(), uploadBean.getSquareId(), 10, m38790a(uploadBean));
            }
        } else {
            C10650ay.m36467a("暂未上架，请耐心等待！");
        }
    }

    /* renamed from: a */
    private ArrayList<String> m38790a(UploadBean uploadBean) {
        UploadBean.AllCoversBean allCovers;
        ArrayList<String> arrayList = new ArrayList<>();
        if (!(uploadBean == null || (allCovers = uploadBean.getAllCovers()) == null)) {
            String horizontal_large = allCovers.getHorizontal_large();
            String vertical_large = allCovers.getVertical_large();
            if (!TextUtils.isEmpty(horizontal_large)) {
                vertical_large = horizontal_large;
            }
            if (TextUtils.isEmpty(vertical_large)) {
                return arrayList;
            }
            String[] split = vertical_large.split(C16737c.f52602r);
            if (split.length == 1) {
                arrayList.add(split[0]);
            } else if (split.length > 1) {
                arrayList.addAll(Arrays.asList(split));
            }
        }
        return arrayList;
    }
}
