package com.toad.jcchat.view;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.TopicData;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.p398b.AbstractC13597v;
import com.toad.jcchat.p398b.C13519d;
import com.toad.jcchat.view.GroupCreateAdapter;
import com.toad.jcchat.widgets.BottomDialog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* loaded from: classes5.dex */
public class GroupCreateActivity extends JCCoreBasicActivity implements AbstractC13952g {

    /* renamed from: a */
    BottomDialog f47788a;

    /* renamed from: b */
    Toolbar f47789b;

    /* renamed from: c */
    LoadRecyclerView f47790c;

    /* renamed from: d */
    GroupCreateAdapter f47791d;

    /* renamed from: e */
    AbstractC13597v f47792e;

    /* renamed from: f */
    TextView f47793f;

    /* renamed from: g */
    TextView f47794g;

    /* renamed from: h */
    ArrayList<JCCoreUserData> f47795h;

    /* renamed from: i */
    TextView f47796i;

    /* renamed from: j */
    RelativeLayout f47797j;

    /* renamed from: k */
    FrameLayout f47798k;

    /* renamed from: l */
    ImageView f47799l;

    /* renamed from: o */
    private BGAPhotoHelper f47802o;

    /* renamed from: n */
    private int f47801n = 1;

    /* renamed from: m */
    String f47800m = "";

    /* renamed from: a */
    public void m25746a() {
        if (this.f47791d.getItemCount() < 1) {
            JCCoreApplication.showJcToast("群成员不能为空或者请选择群成员");
            return;
        }
        String a = this.f47792e.mo25940a();
        if (JCCoreHttpInterface.isNull(this.f47800m)) {
            JCCoreApplication.showJcToast("请输入群名称");
            return;
        }
        ArrayList<JCCoreUserData> a2 = this.f47791d.m25741a();
        long[] jArr = new long[a2.size()];
        for (int i = 0; i < a2.size(); i++) {
            jArr[i] = a2.get(i).getId();
        }
        this.f47792e.mo25938a(a, this.f47800m, jArr);
    }

    /* renamed from: a */
    public void m25745a(int i) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f47801n).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
    }

    /* renamed from: a */
    public void m25744a(int i, Map<String, Object> map) {
        BottomDialog bottomDialog = new BottomDialog(this, i, new BottomDialog.AbstractC13966a() { // from class: com.toad.jcchat.view.GroupCreateActivity.8
            @Override // com.toad.jcchat.widgets.BottomDialog.AbstractC13966a
            /* renamed from: a */
            public void mo25548a(BottomDialog.ITEM item, int i2, Map<String, Object> map2) {
                if (i2 != 104) {
                    return;
                }
                if (BottomDialog.ITEM.ITEM1 == item) {
                    GroupCreateActivity.this.m25745a(101);
                } else if (BottomDialog.ITEM.ITEM2 == item) {
                    GroupCreateActivity.this.m25743b(103);
                }
            }
        }, map);
        this.f47788a = bottomDialog;
        bottomDialog.m25550a();
    }

    @Override // com.toad.jcchat.view.AbstractC13952g
    /* renamed from: a */
    public void mo25600a(GroupBean groupBean) {
        if (groupBean != null) {
            Topic topic = Cache.getTinode().getTopic(TopicData.group2Object(groupBean.getId(), groupBean.getLogo(), groupBean.getName(), groupBean.getTopic()));
            if (topic != null) {
                showWaitDialog();
                C13472a.m26100a().m26063b(this, topic, new AbstractC13499f() { // from class: com.toad.jcchat.view.GroupCreateActivity.6
                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25620a() {
                        GroupCreateActivity.this.startActivity(new Intent(GroupCreateActivity.this, MessageActivity.class));
                        GroupCreateActivity.this.hideWwatDialog();
                        AppManager.getInst().releaseAcitivitiesByClass(GroupCreateSelectMenberActivity.class, GroupCreateActivity.class);
                    }

                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25619a(int i, String str) {
                        JCCoreApplication.showJcToast(str);
                        GroupCreateActivity.this.hideWwatDialog();
                    }
                });
                return;
            }
            showWaitDialog();
            C13472a.m26100a().m26089a(this, groupBean, new AbstractC13499f() { // from class: com.toad.jcchat.view.GroupCreateActivity.7
                @Override // com.toad.jcchat.p397a.AbstractC13499f
                /* renamed from: a */
                public void mo25620a() {
                    GroupCreateActivity.this.startActivity(new Intent(GroupCreateActivity.this, MessageActivity.class));
                    GroupCreateActivity.this.hideWwatDialog();
                    AppManager.getInst().releaseAcitivitiesByClass(GroupCreateSelectMenberActivity.class, GroupCreateActivity.class);
                }

                @Override // com.toad.jcchat.p397a.AbstractC13499f
                /* renamed from: a */
                public void mo25619a(int i, String str) {
                    JCCoreApplication.showJcToast(str);
                    GroupCreateActivity.this.hideWwatDialog();
                }
            });
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13952g
    /* renamed from: b */
    public void mo25599b() {
        showWaitDialog();
    }

    /* renamed from: b */
    public void m25743b(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
            return;
        }
        BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
        this.f47802o = bGAPhotoHelper;
        try {
            startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
        } catch (Exception unused) {
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13952g
    /* renamed from: c */
    public void mo25598c() {
        hideWwatDialog();
    }

    /* renamed from: d */
    public void m25742d() {
        int itemCount = this.f47791d.getItemCount();
        TextView textView = this.f47796i;
        textView.setText("群成员" + itemCount + "人");
    }

    @Override // com.toad.jcchat.view.AbstractC13952g
    /* renamed from: e */
    public void mo25597e() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupCreateActivity.5
            @Override // java.lang.Runnable
            public void run() {
                Glide.with((FragmentActivity) GroupCreateActivity.this).load(GroupCreateActivity.this.f47792e.mo25940a()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_icon_qunliao)).into(GroupCreateActivity.this.f47799l);
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13952g
    /* renamed from: f */
    public void mo25596f() {
        showWaitDialog();
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra("menbers", this.f47791d.m25741a());
        intent.putExtra("nickName", this.f47800m);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.toad.jcchat.view.AbstractC13952g
    /* renamed from: g */
    public void mo25595g() {
        hideWwatDialog();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 3) {
                try {
                    if (i == 101) {
                        ArrayList<String> selectedPhotos = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                        if (selectedPhotos.size() >= 1) {
                            BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                            this.f47802o = bGAPhotoHelper;
                            startActivityForResult(bGAPhotoHelper.getCropIntent(selectedPhotos.get(0), 200, 200), 3);
                        } else {
                            return;
                        }
                    } else if (i == 103) {
                        ArrayList arrayList = new ArrayList(Arrays.asList(this.f47802o.getCameraFilePath()));
                        if (arrayList.size() >= 1) {
                            BGAPhotoHelper bGAPhotoHelper2 = new BGAPhotoHelper(PathUtils.getPathFile());
                            this.f47802o = bGAPhotoHelper2;
                            startActivityForResult(bGAPhotoHelper2.getCropIntent((String) arrayList.get(0), 200, 200), 3);
                        } else {
                            return;
                        }
                    } else if (i == 105) {
                        String stringExtra = intent.getStringExtra("nickName");
                        this.f47800m = stringExtra;
                        this.f47794g.setText(JCCoreHttpInterface.isNull(stringExtra) ? "" : this.f47800m);
                    }
                } catch (Exception e) {
                    this.f47802o.deleteCropFile();
                    BGAPhotoPickerUtil.show("不支持裁剪");
                    e.printStackTrace();
                }
            } else {
                this.f47792e.mo25939a(this.f47802o.getCropFilePath());
            }
        } else if (i == 3) {
            this.f47802o.deleteCameraFile();
            this.f47802o.deleteCropFile();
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
        setContentView(C13465R.C13469layout.jcchat_activity_groupcreate);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47789b = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("创建群聊");
        Serializable serializableExtra = getIntent().getSerializableExtra("menbers");
        if (!(serializableExtra instanceof ArrayList)) {
            finish();
            return;
        }
        this.f47800m = getIntent().getStringExtra("nickName");
        this.f47795h = (ArrayList) serializableExtra;
        this.f47796i = (TextView) findViewById(C13465R.C13468id.tv_menbercount);
        this.f47790c = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f47793f = (TextView) findViewById(C13465R.C13468id.tv_create);
        this.f47794g = (TextView) findViewById(C13465R.C13468id.tv_name);
        this.f47797j = (RelativeLayout) findViewById(C13465R.C13468id.layout_logo);
        this.f47799l = (ImageView) findViewById(C13465R.C13468id.iv_logo);
        this.f47798k = (FrameLayout) findViewById(C13465R.C13468id.layout_nickName);
        this.f47790c.setLayoutManager(new LinearLayoutManager(this));
        GroupCreateAdapter groupCreateAdapter = new GroupCreateAdapter(this);
        this.f47791d = groupCreateAdapter;
        this.f47790c.setAdapter(groupCreateAdapter);
        this.f47790c.setEmptyView(findViewById(C13465R.C13468id.jccore_layout_empty));
        this.f47792e = new C13519d(this, this);
        this.f47793f.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupCreateActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupCreateActivity.this.m25746a();
            }
        });
        this.f47791d.m25737a(this.f47795h);
        m25742d();
        this.f47791d.m25739a(new GroupCreateAdapter.AbstractC13761b() { // from class: com.toad.jcchat.view.GroupCreateActivity.2
            @Override // com.toad.jcchat.view.GroupCreateAdapter.AbstractC13761b
            /* renamed from: a */
            public void mo25735a(int i) {
                GroupCreateActivity.this.m25742d();
            }
        });
        this.f47797j.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupCreateActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupCreateActivity.this.m25744a(104, new HashMap());
            }
        });
        this.f47798k.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupCreateActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupCreateActivity.this.startActivityForResult(new Intent(GroupCreateActivity.this, EditNicknameGroupActivity.class), 105);
            }
        });
        this.f47794g.setText(JCCoreHttpInterface.isNull(this.f47800m) ? "" : this.f47800m);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103) {
            if (iArr.length > 0 && iArr[0] == 0) {
                BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                this.f47802o = bGAPhotoHelper;
                try {
                    startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
                    return;
                } catch (Exception unused) {
                    BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
                    return;
                }
            }
        } else if (i != 101) {
            return;
        } else {
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f47801n).selectedPhotos(null).pauseOnScroll(false).build(), i);
                return;
            }
        }
        JCCoreApplication.showJcToast("权限被拒绝");
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
