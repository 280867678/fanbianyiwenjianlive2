package com.toad.jcchat.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.GroupMenberBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.p398b.AbstractC13600y;
import com.toad.jcchat.p398b.C13523e;
import com.toad.jcchat.view.GroupDetailAdapter;
import com.toad.jcchat.widgets.BottomDialog;
import com.toad.jcchat.widgets.C13991c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* loaded from: classes5.dex */
public class GroupDetailActivity extends JCCoreBasicActivity implements GroupDetailAdapter.AbstractC13791c, AbstractC13953h {

    /* renamed from: a */
    AbstractC13600y f47859a;

    /* renamed from: b */
    Toolbar f47860b;

    /* renamed from: c */
    LoadRecyclerView f47861c;

    /* renamed from: d */
    GroupDetailAdapter f47862d;

    /* renamed from: e */
    TextView f47863e;

    /* renamed from: f */
    BottomDialog f47864f;

    /* renamed from: g */
    private BGAPhotoHelper f47865g;

    /* renamed from: a */
    public void m25721a() {
        List<GroupMenberBean> e = this.f47859a.mo25930e();
        if (e != null) {
            this.f47862d.m25714a(e);
        }
    }

    /* renamed from: a */
    public void m25720a(int i) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(1).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13953h
    /* renamed from: a */
    public void mo25594a(final JCCoreUserData jCCoreUserData) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupDetailActivity.6
            @Override // java.lang.Runnable
            public void run() {
                if (!GroupDetailActivity.this.isFinishing() && !GroupDetailActivity.this.isDestroyed()) {
                    C13472a a = C13472a.m26100a();
                    if (a.m26071a("" + jCCoreUserData.getId()) != null || jCCoreUserData.getAllowStranger() == 1) {
                        C13472a.m26100a().m26088a(GroupDetailActivity.this, jCCoreUserData, new AbstractC13499f() { // from class: com.toad.jcchat.view.GroupDetailActivity.6.1
                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25620a() {
                                GroupDetailActivity.this.hideWwatDialog();
                                GroupDetailActivity.this.finish();
                                GroupDetailActivity.this.startActivity(new Intent(GroupDetailActivity.this, MessageActivity.class));
                            }

                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25619a(int i, String str) {
                                JCCoreApplication.showJcToast(str);
                                GroupDetailActivity.this.hideWwatDialog();
                            }
                        });
                        return;
                    }
                    GroupDetailActivity.this.hideWwatDialog();
                    JCCoreApplication.showJcToast("对方不允许被加好友");
                }
            }
        });
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: a */
    public void mo25711a(String str) {
        ArrayList<Object> arrayList = new ArrayList<>();
        boolean isNull = JCCoreHttpInterface.isNull(str);
        Object obj = str;
        if (isNull) {
            obj = Integer.valueOf(C13465R.C13467drawable.jcchat_icon_qunliao);
        }
        arrayList.add(obj);
        startActivity(new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList).build());
    }

    /* renamed from: b */
    public void m25719b() {
        BottomDialog bottomDialog = new BottomDialog(this, 0, new BottomDialog.AbstractC13966a() { // from class: com.toad.jcchat.view.GroupDetailActivity.2
            @Override // com.toad.jcchat.widgets.BottomDialog.AbstractC13966a
            /* renamed from: a */
            public void mo25548a(BottomDialog.ITEM item, int i, Map<String, Object> map) {
                if (BottomDialog.ITEM.ITEM1 == item) {
                    GroupDetailActivity.this.m25720a(105);
                } else if (BottomDialog.ITEM.ITEM2 == item) {
                    Log.e("摄像机", "" + i + "  /  " + item.toString());
                    GroupDetailActivity.this.m25718b(106);
                }
            }
        }, null);
        this.f47864f = bottomDialog;
        bottomDialog.m25550a();
    }

    /* renamed from: b */
    public void m25718b(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
            return;
        }
        BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
        this.f47865g = bGAPhotoHelper;
        try {
            startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
        } catch (Exception unused) {
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13953h
    /* renamed from: c */
    public void mo25593c() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupDetailActivity.3
            @Override // java.lang.Runnable
            public void run() {
                GroupDetailActivity.this.f47862d.notifyItemChanged(0);
            }
        });
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: c */
    public void mo25710c(int i) {
        Object a = this.f47862d.m25716a(i);
        if (a instanceof GroupMenberBean) {
            final GroupMenberBean groupMenberBean = (GroupMenberBean) a;
            C13991c.m25458b(this, groupMenberBean.getNickname(), new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailActivity.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    GroupDetailActivity.this.f47859a.mo25934a(groupMenberBean);
                }
            });
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13953h
    /* renamed from: d */
    public void mo25592d() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupDetailActivity.4
            @Override // java.lang.Runnable
            public void run() {
                GroupDetailActivity.this.m25721a();
            }
        });
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: d */
    public void mo25709d(int i) {
        Object a = this.f47862d.m25716a(i);
        if (a instanceof GroupMenberBean) {
            Intent intent = new Intent(this, UserDetailActivity.class);
            intent.putExtra(TopicDb.COLUMN_NAME_USERID, ((GroupMenberBean) a).getId());
            startActivity(intent);
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13953h
    /* renamed from: e */
    public void mo25591e() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: e */
    public void mo25708e(int i) {
        Object a = this.f47862d.m25716a(i);
        if (a instanceof GroupMenberBean) {
            GroupMenberBean groupMenberBean = (GroupMenberBean) a;
            if (JCCoreInterface.getInstance().getJcCoreUserData().getId() != groupMenberBean.getId()) {
                this.f47859a.mo25935a(groupMenberBean.getId());
            }
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13953h
    /* renamed from: f */
    public void mo25590f() {
        hideWwatDialog();
    }

    @Override // android.app.Activity
    public void finish() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            hideSoftInput(currentFocus);
        }
        setResult(-1);
        super.finish();
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: g */
    public void mo25707g() {
        m25719b();
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: h */
    public void mo25706h() {
        startActivityForResult(new Intent(this, EditNicknameGroupDetailActivity.class), 203);
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: i */
    public void mo25705i() {
        startActivityForResult(new Intent(this, GroupAddMenberSelectMenberActivity.class), 202);
    }

    @Override // com.toad.jcchat.view.GroupDetailAdapter.AbstractC13791c
    /* renamed from: j */
    public void mo25704j() {
        startActivityForResult(new Intent(this, MgrSetActivity.class), 202);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 3) {
                try {
                    if (i == 105) {
                        ArrayList<String> selectedPhotos = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                        if (selectedPhotos.size() >= 1) {
                            BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                            this.f47865g = bGAPhotoHelper;
                            startActivityForResult(bGAPhotoHelper.getCropIntent(selectedPhotos.get(0), 200, 200), 3);
                        } else {
                            return;
                        }
                    } else if (i == 106) {
                        ArrayList arrayList = new ArrayList(Arrays.asList(this.f47865g.getCameraFilePath()));
                        if (arrayList.size() >= 1) {
                            BGAPhotoHelper bGAPhotoHelper2 = new BGAPhotoHelper(PathUtils.getPathFile());
                            this.f47865g = bGAPhotoHelper2;
                            startActivityForResult(bGAPhotoHelper2.getCropIntent((String) arrayList.get(0), 200, 200), 3);
                        } else {
                            return;
                        }
                    } else if (i == 202) {
                        this.f47859a.mo25932b();
                        Topic d = C13472a.m26100a().m26056d();
                        if (d != null) {
                            d.noteRead();
                        }
                    } else if (i == 203) {
                        this.f47862d.notifyItemChanged(0);
                    }
                } catch (Exception e) {
                    this.f47865g.deleteCropFile();
                    BGAPhotoPickerUtil.show("不支持裁剪");
                    e.printStackTrace();
                }
            } else {
                this.f47859a.mo25933a(this.f47865g.getCropFilePath());
            }
        } else if (i == 3) {
            this.f47865g.deleteCameraFile();
            this.f47865g.deleteCropFile();
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_groupdetails);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47860b = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("群详情");
        Topic d = C13472a.m26100a().m26056d();
        if (d == null) {
            finish();
        }
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_next);
        this.f47863e = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C13991c.m25454e(GroupDetailActivity.this, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailActivity.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        try {
                            GroupDetailActivity.this.f47859a.mo25931c();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        });
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f47861c = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        GroupDetailAdapter groupDetailAdapter = new GroupDetailAdapter(this, d, this);
        this.f47862d = groupDetailAdapter;
        this.f47861c.setAdapter(groupDetailAdapter);
        this.f47859a = new C13523e(this, this, d);
        mo25593c();
        m25721a();
        this.f47859a.mo25936a();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 106) {
            BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
            this.f47865g = bGAPhotoHelper;
            try {
                startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
            } catch (Exception unused) {
                BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
            }
        } else if (i == 105) {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(1).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        setResult(-1);
        finish();
        return super.onSupportNavigateUp();
    }
}
