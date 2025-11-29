package com.one.cucumber.p292ui.mine;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.support.p022v7.widget.CardView;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.helper.ItemTouchHelper;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ChargeBean;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.SplitFileInfo;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.entity.UploadInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.main.LocalBean;
import com.one.cucumber.main.channel.AbstractC9253b;
import com.one.cucumber.main.channel.ChannelButtonCallback;
import com.one.cucumber.net.NetUtils;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p276a.AbstractC8622a;
import com.one.cucumber.p278c.C8866a;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8945d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.EditUploadInfoActivity;
import com.one.cucumber.p292ui.mine.TopicListActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.VideoLocalPlayActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10641at;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10722v;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11019c;
import com.one.cucumber.widget.C11066m;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.success.wtsecret.p335b.C11990a;
import com.zhihu.matisse.C17381b;
import com.zhihu.matisse.C17384c;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17399a;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import com.zhihu.matisse.p452b.p453a.C17383a;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity */
/* loaded from: classes3.dex */
public class EditUploadInfoActivity extends BaseActivity implements View.OnTouchListener, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemLongClickListener {

    /* renamed from: a */
    private static final int f32981a = 2001;

    /* renamed from: b */
    private static final int f32982b = 2002;

    /* renamed from: c */
    private static final String f32983c = "key_video_info";

    /* renamed from: d */
    private static final String f32984d = "key_url";

    /* renamed from: e */
    private static final String f32985e = "key_upload_type";

    /* renamed from: f */
    private static final String f32986f = "key_mode";

    /* renamed from: g */
    private static final String f32987g = "key_topic";

    /* renamed from: h */
    private static final int f32988h = 9;

    /* renamed from: A */
    private LinearLayout f32989A;

    /* renamed from: B */
    private RecyclerView f32990B;

    /* renamed from: C */
    private TextView f32991C;

    /* renamed from: D */
    private LinearLayout f32992D;

    /* renamed from: E */
    private TextView f32993E;

    /* renamed from: F */
    private TextView f32994F;

    /* renamed from: G */
    private TextView f32995G;

    /* renamed from: H */
    private TextView f32996H;

    /* renamed from: I */
    private LinearLayout f32997I;

    /* renamed from: J */
    private TextView f32998J;

    /* renamed from: K */
    private LinearLayout f32999K;

    /* renamed from: L */
    private TextView f33000L;

    /* renamed from: M */
    private TextView f33001M;

    /* renamed from: N */
    private LinearLayout f33002N;

    /* renamed from: O */
    private int f33003O;

    /* renamed from: P */
    private int f33004P;

    /* renamed from: Q */
    private String f33005Q;

    /* renamed from: R */
    private UploadInfo f33006R;

    /* renamed from: S */
    private ArrayList<LocalBean> f33007S;

    /* renamed from: T */
    private ArrayList<ChargeBean> f33008T;

    /* renamed from: U */
    private Classify f33009U;

    /* renamed from: V */
    private LocalBean f33010V;

    /* renamed from: W */
    private ChargeBean f33011W;

    /* renamed from: X */
    private ArrayList<LabelSearch.SubclassBean> f33012X;

    /* renamed from: Y */
    private TopicBean f33013Y;

    /* renamed from: Z */
    private MyVideoBean f33014Z;

    /* renamed from: ac */
    private BaseQuickAdapter<String, BaseViewHolder> f33017ac;

    /* renamed from: ad */
    private boolean f33018ad;

    /* renamed from: l */
    private EditText f33022l;

    /* renamed from: m */
    private EditText f33023m;

    /* renamed from: n */
    private TextView f33024n;

    /* renamed from: o */
    private TextView f33025o;

    /* renamed from: p */
    private TextView f33026p;

    /* renamed from: q */
    private TextView f33027q;

    /* renamed from: r */
    private ImageView f33028r;

    /* renamed from: s */
    private ImageView f33029s;

    /* renamed from: t */
    private View f33030t;

    /* renamed from: u */
    private LinearLayout f33031u;

    /* renamed from: v */
    private LinearLayout f33032v;

    /* renamed from: w */
    private CardView f33033w;

    /* renamed from: x */
    private LinearLayout f33034x;

    /* renamed from: y */
    private LinearLayout f33035y;

    /* renamed from: z */
    private TextView f33036z;

    /* renamed from: i */
    private int f33019i = 101;

    /* renamed from: j */
    private int f33020j = 102;

    /* renamed from: k */
    private int f33021k = 103;

    /* renamed from: aa */
    private boolean f33015aa = false;

    /* renamed from: ab */
    private Map<String, Long> f33016ab = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$c */
    /* loaded from: classes4.dex */
    public interface AbstractC9865c {
        /* renamed from: a */
        void mo38958a(String str, List<String> list);
    }

    /* renamed from: a */
    public static void m39001a(Context context, String str, int i) {
        m39000a(context, str, i, null);
    }

    /* renamed from: a */
    public static void m39000a(Context context, String str, int i, TopicBean topicBean) {
        Intent intent = new Intent(context, EditUploadInfoActivity.class);
        intent.putExtra(f32984d, str);
        intent.putExtra(f32985e, i);
        intent.putExtra(f32986f, 2001);
        if (topicBean != null) {
            intent.putExtra(f32987g, topicBean);
        }
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m39002a(Context context, UploadInfo uploadInfo) {
        Intent intent = new Intent(context, EditUploadInfoActivity.class);
        intent.putExtra(f32983c, uploadInfo);
        intent.putExtra(f32986f, 2002);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f33012X = new ArrayList<>();
        Intent intent = getIntent();
        this.f33003O = intent.getIntExtra(f32986f, -1);
        this.f33013Y = (TopicBean) intent.getSerializableExtra(f32987g);
        TopicBean topicBean = this.f33013Y;
        if (topicBean != null) {
            this.f32998J.setText(topicBean.getTopicName());
        }
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ChannelButtonCallback(this));
        itemTouchHelper.attachToRecyclerView(this.f32990B);
        this.f33017ac = new C9866d(C8607R.C8611layout.item_pic, itemTouchHelper);
        this.f33017ac.setOnItemClickListener(this);
        this.f33017ac.setOnItemLongClickListener(this);
        this.f32990B.setLayoutManager(new GridLayoutManager(this, 3));
        this.f32990B.setAdapter(this.f33017ac);
        this.f33017ac.addData((BaseQuickAdapter<String, BaseViewHolder>) "");
        String a = C8915i.m41417a(1015);
        TextView textView = this.f33001M;
        textView.setText("网页版上传视频地址:\n" + a);
        int i = this.f33003O;
        if (i == 2001) {
            this.f33005Q = intent.getStringExtra(f32984d);
            this.f33004P = intent.getIntExtra(f32985e, -1);
            this.f33027q.setText(C8607R.string.upload);
        } else if (i == 2002) {
            this.f33006R = (UploadInfo) intent.getSerializableExtra(f32983c);
            this.f33004P = this.f33006R.getUploadType();
            m38997a(this.f33006R);
        }
        m39003a(this.f33004P);
        int i2 = this.f33004P;
        if (i2 == 23501) {
            this.f33023m.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            Bitmap b = m38980b(this.f33005Q);
            if (b.getHeight() > b.getWidth()) {
                C10722v.m36055a("该视频为竖屏");
                this.f33028r.setImageBitmap(b);
            } else {
                C10722v.m36055a("该视频为横屏");
                this.f33030t.setVisibility(8);
            }
            this.f33029s.setImageBitmap(b);
            TextView textView2 = this.f33036z;
            textView2.setText(C10724x.m35985e(((C10722v.m36054b(this.f33005Q) / 1000) / 60) + ""));
        } else if (i2 == 23502) {
            this.f33023m.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            Glide.with(getmContext()).asGif().load(this.f33005Q).into(this.f33028r);
        } else if (i2 == 23503) {
            this.f33023m.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
        } else if (i2 == 23504) {
            this.f33023m.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            if (this.f33005Q.toLowerCase().endsWith(".mp4")) {
                Bitmap b2 = m38980b(this.f33005Q);
                if (b2.getHeight() > b2.getWidth()) {
                    C10722v.m36055a("该视频为竖屏");
                    this.f33028r.setImageBitmap(b2);
                } else {
                    C10722v.m36055a("该视频为横屏");
                    this.f33030t.setVisibility(8);
                }
                this.f33029s.setImageBitmap(b2);
                TextView textView3 = this.f33036z;
                textView3.setText(C10724x.m35985e(((C10722v.m36054b(this.f33005Q) / 1000) / 60) + ""));
                return;
            }
            Glide.with(getmContext()).asGif().load(this.f33005Q).into(this.f33028r);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_edit_video;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33022l = (EditText) findViewById(C8607R.C8610id.et_title);
        this.f33023m = (EditText) findViewById(C8607R.C8610id.et_video_info);
        this.f33024n = (TextView) findViewById(C8607R.C8610id.tv_cls);
        this.f33025o = (TextView) findViewById(C8607R.C8610id.tv_local);
        this.f33027q = (TextView) findViewById(C8607R.C8610id.tv_upload);
        this.f33028r = (ImageView) findViewById(C8607R.C8610id.iv_cover);
        this.f33029s = (ImageView) findViewById(C8607R.C8610id.iv_back_cover);
        this.f33030t = findViewById(C8607R.C8610id.v_mask);
        this.f33036z = (TextView) findViewById(C8607R.C8610id.tv_time);
        this.f33026p = (TextView) findViewById(C8607R.C8610id.tv_label);
        this.f33031u = (LinearLayout) findViewById(C8607R.C8610id.ll_title);
        this.f33032v = (LinearLayout) findViewById(C8607R.C8610id.ll_cls);
        this.f33034x = (LinearLayout) findViewById(C8607R.C8610id.ll_local);
        this.f33035y = (LinearLayout) findViewById(C8607R.C8610id.ll_label);
        this.f32989A = (LinearLayout) findViewById(C8607R.C8610id.ll_info);
        this.f32991C = (TextView) findViewById(C8607R.C8610id.tv_video_charge);
        this.f32990B = (RecyclerView) findViewById(C8607R.C8610id.recycleView);
        this.f32992D = (LinearLayout) findViewById(C8607R.C8610id.ll_video_charge);
        this.f32993E = (TextView) findViewById(C8607R.C8610id.tv_code_hint);
        this.f33033w = (CardView) findViewById(C8607R.C8610id.cv_video);
        this.f32994F = (TextView) findViewById(C8607R.C8610id.tv_drag_hint);
        this.f32995G = (TextView) findViewById(C8607R.C8610id.tv_required);
        this.f32996H = (TextView) findViewById(C8607R.C8610id.tv_optional);
        this.f32997I = (LinearLayout) findViewById(C8607R.C8610id.ll_talk);
        this.f32998J = (TextView) findViewById(C8607R.C8610id.tv_talk);
        this.f32999K = (LinearLayout) findViewById(C8607R.C8610id.ll_link_video);
        this.f33000L = (TextView) findViewById(C8607R.C8610id.tv_link_video);
        this.f33001M = (TextView) findViewById(C8607R.C8610id.tv_web_upload);
        this.f33002N = (LinearLayout) findViewById(C8607R.C8610id.ll_web_link);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (!m39004a()) {
            int id = view.getId();
            if (id == C8607R.C8610id.iv_back) {
                finish();
            } else if (id == C8607R.C8610id.ll_cls) {
                C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30217i);
                UploadClassifyActivity.m38803a(this, this.f33019i);
            } else if (id == C8607R.C8610id.ll_local) {
                C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30218j);
                m38984b();
            } else if (id == C8607R.C8610id.iv_cover) {
                VideoLocalPlayActivity.m37198a(this, "file://" + this.f33005Q);
            } else if (id == C8607R.C8610id.ll_label) {
                UploadLabelActivity.m38799a(this, 4, this.f33020j, this.f33012X);
            } else if (id == C8607R.C8610id.ll_video_charge) {
                m38978c();
            } else if (id == C8607R.C8610id.tv_upload) {
                C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30212d);
                if (!this.f33015aa) {
                    String trim = this.f33023m.getText().toString().trim();
                    if (TextUtils.isEmpty(trim)) {
                        C10650ay.m36472a(C8607R.string.info_cannot_empty);
                    } else if (C10680c.m36294f(trim)) {
                        C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
                    } else {
                        ArrayList<LabelSearch.SubclassBean> arrayList = this.f33012X;
                        if (arrayList == null || arrayList.size() <= 0) {
                            C10650ay.m36467a(getString(C8607R.string.choose_one_label));
                            return;
                        }
                        if (this.f33004P == 23501) {
                            String trim2 = this.f33022l.getText().toString().trim();
                            if (TextUtils.isEmpty(trim2)) {
                                C10650ay.m36472a(C8607R.string.title_cannot_empty);
                                return;
                            } else if (C10680c.m36294f(trim2)) {
                                C10650ay.m36467a(getString(C8607R.string.cant_input_emoji));
                                return;
                            } else if (this.f33009U == null) {
                                C10650ay.m36467a(getString(C8607R.string.no_choose_classify));
                                return;
                            } else if (this.f33010V == null) {
                                C10650ay.m36467a(getString(C8607R.string.no_choose_local));
                                return;
                            }
                        }
                        List<String> arrayList2 = new ArrayList<>();
                        if (this.f33004P == 23503) {
                            if (this.f33017ac.getData().size() <= 1) {
                                C10650ay.m36467a("至少选择一张图片");
                                return;
                            }
                            arrayList2 = this.f33017ac.getData();
                        }
                        this.f33027q.setTextColor(getResources().getColor(C8607R.color.dd_desc));
                        this.f33015aa = true;
                        int i = this.f33003O;
                        if (i == 2001) {
                            showWaitingDialog();
                            this.loadingDialog.setCancelable(false);
                            if (arrayList2.size() <= 0) {
                                arrayList2.add(this.f33005Q);
                            }
                            m38985a(arrayList2);
                        } else if (i == 2002) {
                            UploadInfo c = m38976c(this.f33006R.getHash());
                            if (C8945d.m41265f(c) != null) {
                                c.setStatus(this.f33006R.getStatus());
                                c.setSplitFileInfo(this.f33006R.getSplitFileInfo());
                                C8945d.m41270c(c);
                            } else {
                                C10650ay.m36472a(C8607R.string.video_upload_pass_not_edit);
                            }
                            finish();
                        }
                    }
                }
            } else if (id == C8607R.C8610id.ll_talk) {
                TopicListActivity.m38814a(this, new TopicListActivity.AbstractC9913a() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$gN_qLY8fhCbigh7WPqStW-xOmGg
                    @Override // com.one.cucumber.p292ui.mine.TopicListActivity.AbstractC9913a
                    public final void callback(TopicBean topicBean) {
                        EditUploadInfoActivity.this.m38998a(topicBean);
                    }
                });
            } else if (id == C8607R.C8610id.ll_link_video) {
                LinkUploadActivity.m38873a(this, new AbstractC8622a() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$EXvJCdNefvjmTn19HZOheEKJ8ys
                    @Override // com.one.cucumber.p276a.AbstractC8622a
                    public final void callback(Object obj) {
                        EditUploadInfoActivity.this.m38999a((MyVideoBean) obj);
                    }
                });
            } else if (id == C8607R.C8610id.tv_copy_web) {
                ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
                ClipData newPlainText = ClipData.newPlainText("", C8915i.m41417a(1015));
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(newPlainText);
                    Toast.makeText(this.mContext, "已复制", 0).show();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38998a(TopicBean topicBean) {
        this.f33013Y = topicBean;
        if (topicBean != null) {
            this.f32998J.setText(topicBean.getTopicName());
        } else {
            this.f32998J.setText("选择话题");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38999a(MyVideoBean myVideoBean) {
        this.f33014Z = myVideoBean;
        if (myVideoBean != null) {
            this.f33000L.setText(myVideoBean.getMovName());
        } else {
            this.f33000L.setText("选择完整影片");
        }
        LinkUploadActivity.f33201d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C10641at.m36498k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.f33019i == i && i2 == -1) {
            this.f33009U = (Classify) intent.getSerializableExtra("result");
            Classify classify = this.f33009U;
            if (classify != null) {
                this.f33024n.setText(classify.getClsName());
            }
        }
        if (this.f33020j == i && i2 == -1) {
            this.f33012X = (ArrayList) intent.getSerializableExtra("label_result");
            this.f33026p.setText(m38986a(this.f33012X));
        }
        if (this.f33021k == i && i2 == -1) {
            List<String> b = C17381b.m18536b(intent);
            List<String> data = this.f33017ac.getData();
            ArrayList arrayList = new ArrayList(data);
            arrayList.retainAll(b);
            if (arrayList.size() > 0) {
                C10650ay.m36467a("图片已被选中，请重新选择");
                return;
            }
            int size = data.size();
            int size2 = b.size();
            data.remove("");
            data.addAll(b);
            if (size + size2 <= 9) {
                data.add("");
            }
            this.f33017ac.replaceData(data);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        try {
            List data = baseQuickAdapter.getData();
            if (TextUtils.isEmpty((String) data.get(i))) {
                C17384c a = C17381b.m18542a(this).m18538a(EnumSet.of(MimeType.JPEG, MimeType.PNG, MimeType.BMP), true).m18519a(true).m18517b(true).m18515c(false).m18528a(C8607R.style.Matisse_theme1);
                a.m18523a(new C17399a(true, C10680c.m36263u() + ".imgProvider")).m18518b(10 - data.size()).m18513d(false).m18521a(CropImageView.Style.CIRCLE).m18511e(false).m18525a(new C17383a()).m18506j(this.f33021k);
            }
        } catch (Exception e) {
            C10722v.m36055a("图文选择异常", e);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener
    public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f33018ad = true;
        return false;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        int id = view.getId();
        if (id == C8607R.C8610id.et_title) {
            C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30213e);
            return false;
        } else if (id == C8607R.C8610id.et_video_info) {
            C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30214f);
            return false;
        } else if (id != C8607R.C8610id.et_code) {
            return false;
        } else {
            C8932e.m41311a("我的", C9025c.C9102z.C9118p.f30209a, C9025c.C9102z.C9118p.f30215g);
            return false;
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    @SuppressLint({"ClickableViewAccessibility"})
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_upload, C8607R.C8610id.ll_local, C8607R.C8610id.iv_cover, C8607R.C8610id.ll_cls, C8607R.C8610id.ll_label, C8607R.C8610id.ll_video_charge, C8607R.C8610id.ll_talk, C8607R.C8610id.ll_link_video, C8607R.C8610id.tv_copy_web);
        this.f33022l.setOnTouchListener(this);
        this.f33023m.setOnTouchListener(this);
    }

    /* renamed from: a */
    private void m39003a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 8;
        switch (i) {
            case C8890b.C8896f.f28935a /* 23501 */:
                i11 = C10633an.m36595a().m36558l().getIsUper() == 0 ? 8 : 0;
                i2 = 0;
                i14 = 0;
                i13 = 0;
                i12 = 0;
                i10 = 8;
                i9 = 8;
                i8 = 8;
                i7 = 8;
                i6 = 8;
                i5 = 8;
                i4 = 8;
                i3 = 0;
                this.f33031u.setVisibility(i14);
                this.f32989A.setVisibility(0);
                this.f33033w.setVisibility(i2);
                this.f33032v.setVisibility(i13);
                this.f33034x.setVisibility(i12);
                this.f33035y.setVisibility(0);
                this.f32992D.setVisibility(i11);
                this.f32990B.setVisibility(i10);
                this.f32994F.setVisibility(i9);
                this.f32993E.setVisibility(i8);
                this.f32995G.setVisibility(i7);
                this.f32996H.setVisibility(i6);
                this.f32997I.setVisibility(i5);
                this.f32999K.setVisibility(i4);
                this.f33002N.setVisibility(i3);
                return;
            case C8890b.C8896f.f28936b /* 23502 */:
                i2 = 0;
                i13 = 8;
                i12 = 8;
                i11 = 8;
                i10 = 8;
                i9 = 8;
                i8 = 8;
                i7 = 0;
                i6 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 8;
                this.f33031u.setVisibility(i14);
                this.f32989A.setVisibility(0);
                this.f33033w.setVisibility(i2);
                this.f33032v.setVisibility(i13);
                this.f33034x.setVisibility(i12);
                this.f33035y.setVisibility(0);
                this.f32992D.setVisibility(i11);
                this.f32990B.setVisibility(i10);
                this.f32994F.setVisibility(i9);
                this.f32993E.setVisibility(i8);
                this.f32995G.setVisibility(i7);
                this.f32996H.setVisibility(i6);
                this.f32997I.setVisibility(i5);
                this.f32999K.setVisibility(i4);
                this.f33002N.setVisibility(i3);
                return;
            case C8890b.C8896f.f28937c /* 23503 */:
                i9 = this.f33003O == 2002 ? 8 : 0;
                i2 = 8;
                i13 = 8;
                i12 = 8;
                i11 = 8;
                i10 = 0;
                i8 = 8;
                i7 = 0;
                i6 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 8;
                this.f33031u.setVisibility(i14);
                this.f32989A.setVisibility(0);
                this.f33033w.setVisibility(i2);
                this.f33032v.setVisibility(i13);
                this.f33034x.setVisibility(i12);
                this.f33035y.setVisibility(0);
                this.f32992D.setVisibility(i11);
                this.f32990B.setVisibility(i10);
                this.f32994F.setVisibility(i9);
                this.f32993E.setVisibility(i8);
                this.f32995G.setVisibility(i7);
                this.f32996H.setVisibility(i6);
                this.f32997I.setVisibility(i5);
                this.f32999K.setVisibility(i4);
                this.f33002N.setVisibility(i3);
                return;
            case C8890b.C8896f.f28938d /* 23504 */:
                i2 = 0;
                i13 = 8;
                i12 = 8;
                i11 = 8;
                i10 = 8;
                i9 = 8;
                i8 = 0;
                i7 = 0;
                i6 = 0;
                i5 = 0;
                i4 = 4;
                i3 = 8;
                this.f33031u.setVisibility(i14);
                this.f32989A.setVisibility(0);
                this.f33033w.setVisibility(i2);
                this.f33032v.setVisibility(i13);
                this.f33034x.setVisibility(i12);
                this.f33035y.setVisibility(0);
                this.f32992D.setVisibility(i11);
                this.f32990B.setVisibility(i10);
                this.f32994F.setVisibility(i9);
                this.f32993E.setVisibility(i8);
                this.f32995G.setVisibility(i7);
                this.f32996H.setVisibility(i6);
                this.f32997I.setVisibility(i5);
                this.f32999K.setVisibility(i4);
                this.f33002N.setVisibility(i3);
                return;
            default:
                i2 = 0;
                i14 = 0;
                i13 = 0;
                i12 = 0;
                i11 = 0;
                i10 = 0;
                i9 = 0;
                i8 = 0;
                i7 = 0;
                i6 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
                this.f33031u.setVisibility(i14);
                this.f32989A.setVisibility(0);
                this.f33033w.setVisibility(i2);
                this.f33032v.setVisibility(i13);
                this.f33034x.setVisibility(i12);
                this.f33035y.setVisibility(0);
                this.f32992D.setVisibility(i11);
                this.f32990B.setVisibility(i10);
                this.f32994F.setVisibility(i9);
                this.f32993E.setVisibility(i8);
                this.f32995G.setVisibility(i7);
                this.f32996H.setVisibility(i6);
                this.f32997I.setVisibility(i5);
                this.f32999K.setVisibility(i4);
                this.f33002N.setVisibility(i3);
                return;
        }
    }

    /* renamed from: a */
    private void m38997a(UploadInfo uploadInfo) {
        this.f33012X = uploadInfo.getTagIds();
        this.f33005Q = uploadInfo.getFilePath();
        this.f33027q.setText(C8607R.string.txt_complete);
        this.f33026p.setText(m38986a(this.f33012X));
        this.f33022l.setText(uploadInfo.getTitle());
        this.f33023m.setText(uploadInfo.getInfo());
        this.f33009U = uploadInfo.getCls();
        this.f33013Y = uploadInfo.getTalkBean();
        Classify classify = this.f33009U;
        if (classify != null) {
            this.f33024n.setText(classify.getClsName());
        }
        this.f33010V = uploadInfo.getLocal();
        LocalBean localBean = this.f33010V;
        if (localBean != null) {
            this.f33025o.setText(localBean.getLocalName());
        }
        this.f33011W = uploadInfo.getCharge();
        ChargeBean chargeBean = this.f33011W;
        if (chargeBean != null) {
            this.f32991C.setText(chargeBean.getPackageName());
        }
        TopicBean topicBean = this.f33013Y;
        if (topicBean != null) {
            this.f32998J.setText(topicBean.getTopicName());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<SplitFileInfo.Block> blockPathList = uploadInfo.getSplitFileInfo().getBlockPathList();
        for (int i = 0; i < blockPathList.size(); i++) {
            arrayList.add(blockPathList.get(i).getBlockPath());
        }
        this.f33017ac.replaceData(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Bitmap m38980b(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return mediaMetadataRetriever.getFrameAtTime();
        } catch (Exception unused) {
            return BitmapFactory.decodeResource(getResources(), C8607R.color.color_61white);
        }
    }

    /* renamed from: a */
    public static Bitmap m38988a(String str) {
        Bitmap bitmap = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            Movie decodeStream = Movie.decodeStream(fileInputStream);
            bitmap = Bitmap.createBitmap(decodeStream.width(), decodeStream.height(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            decodeStream.draw(canvas, 0.0f, 0.0f);
            canvas.save();
            fileInputStream.close();
            return bitmap;
        } catch (IOException e) {
            e.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private String m38986a(ArrayList<LabelSearch.SubclassBean> arrayList) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(arrayList.get(i).getName());
            if (i != arrayList.size() - 1) {
                sb.append(" | ");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38987a(final String str, List<String> list) {
        final long currentTimeMillis = System.currentTimeMillis();
        RunnableC9867e eVar = new RunnableC9867e(this, list, new AbstractC9864b() { // from class: com.one.cucumber.ui.mine.EditUploadInfoActivity.1
            @Override // com.one.cucumber.p292ui.mine.EditUploadInfoActivity.AbstractC9864b
            /* renamed from: a */
            protected SplitFileInfo mo38959a(SplitFileInfo splitFileInfo) {
                Bitmap bitmap;
                String blockDir = splitFileInfo.getBlockDir();
                if (EditUploadInfoActivity.this.f33004P == 23501) {
                    EditUploadInfoActivity editUploadInfoActivity = EditUploadInfoActivity.this;
                    bitmap = editUploadInfoActivity.m38980b(editUploadInfoActivity.f33005Q);
                } else if (EditUploadInfoActivity.this.f33004P == 23502) {
                    bitmap = EditUploadInfoActivity.m38988a(EditUploadInfoActivity.this.f33005Q);
                } else if (EditUploadInfoActivity.this.f33004P == 23503) {
                    bitmap = m38967a(splitFileInfo.getBlockPathList().get(0).getBlockPath(), 100, 100);
                } else if (EditUploadInfoActivity.this.f33004P != 23504) {
                    bitmap = null;
                } else if (EditUploadInfoActivity.this.f33005Q.toLowerCase().endsWith(".mp4")) {
                    EditUploadInfoActivity editUploadInfoActivity2 = EditUploadInfoActivity.this;
                    bitmap = editUploadInfoActivity2.m38980b(editUploadInfoActivity2.f33005Q);
                } else {
                    bitmap = EditUploadInfoActivity.m38988a(EditUploadInfoActivity.this.f33005Q);
                }
                if (!TextUtils.isEmpty(blockDir)) {
                    File file = new File(blockDir);
                    if (!file.exists()) {
                        boolean mkdirs = file.mkdirs();
                        C10722v.m36055a("创建上传目录：" + mkdirs);
                    }
                    File file2 = new File(blockDir + "cover.jpg");
                    FileUtils.saveBitmap(bitmap, file2);
                    C10722v.m36055a("保存封面到本地：" + file2.getAbsolutePath());
                    if (bitmap != null) {
                        if (bitmap.getHeight() > bitmap.getWidth()) {
                            splitFileInfo.setCoverVertical(file2.getAbsolutePath());
                        } else {
                            splitFileInfo.setCoverHorizontal(file2.getAbsolutePath());
                        }
                    }
                }
                return splitFileInfo;
            }

            @Override // com.one.cucumber.p292ui.mine.EditUploadInfoActivity.AbstractC9864b
            /* renamed from: b */
            public void mo38952b(SplitFileInfo splitFileInfo) {
                C10722v.m36055a("视频切片完毕，耗时：" + (System.currentTimeMillis() - currentTimeMillis));
                UploadInfo c = EditUploadInfoActivity.this.m38976c(str);
                EditUploadInfoActivity.this.hideWaitingDialog();
                c.setSplitFileInfo(splitFileInfo);
                C8945d.m41276a(c);
                C10537c.m36869a(str, 0);
                UploadVideoActivity.m38752a(EditUploadInfoActivity.this, c);
                EditUploadInfoActivity.this.finish();
            }

            /* renamed from: a */
            public Bitmap m38967a(String str2, int i, int i2) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str2, options);
                options.inSampleSize = m38968a(options, i, i2);
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeFile(str2, options);
            }

            /* renamed from: a */
            public int m38968a(BitmapFactory.Options options, int i, int i2) {
                int i3 = options.outHeight;
                int i4 = options.outWidth;
                int i5 = 1;
                if (i3 > i2 || i4 > i) {
                    int i6 = i3 / 2;
                    int i7 = i4 / 2;
                    while (i6 / i5 > i2 && i7 / i5 > i) {
                        i5 *= 2;
                    }
                }
                return i5;
            }
        });
        C10722v.m36055a("视频开始切片...");
        C8866a.m41471a().execute(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public UploadInfo m38976c(String str) {
        UploadInfo uploadInfo = new UploadInfo();
        uploadInfo.setFilePath(this.f33005Q);
        uploadInfo.setInfo(this.f33023m.getText().toString().trim());
        int i = this.f33004P;
        if (i == 23501) {
            uploadInfo.setTitle(this.f33022l.getText().toString().trim());
            Classify classify = this.f33009U;
            if (classify != null) {
                uploadInfo.setCls(classify);
            }
            LocalBean localBean = this.f33010V;
            if (localBean != null) {
                uploadInfo.setLocal(localBean);
            }
            ChargeBean chargeBean = this.f33011W;
            if (chargeBean != null) {
                uploadInfo.setCharge(chargeBean);
            }
            uploadInfo.setTagIds(this.f33012X);
            uploadInfo.setTime((C10722v.m36054b(this.f33005Q) / 1000) / 60);
            uploadInfo.setMimeType(MimeType.MP4);
            File file = new File(this.f33005Q);
            uploadInfo.setSuffix(file.getName().substring(file.getName().lastIndexOf(".")));
        } else if (i == 23502) {
            uploadInfo.setTagIds(this.f33012X);
            uploadInfo.setTalkBean(this.f33013Y);
            uploadInfo.setLinkVideo(this.f33014Z);
            File file2 = new File(this.f33005Q);
            uploadInfo.setSuffix(file2.getName().substring(file2.getName().lastIndexOf(".")));
            uploadInfo.setMimeType(MimeType.GIF);
        } else if (i == 23503) {
            uploadInfo.setTagIds(this.f33012X);
            uploadInfo.setTalkBean(this.f33013Y);
            uploadInfo.setLinkVideo(this.f33014Z);
            uploadInfo.setMimeType(MimeType.JPEG);
            StringBuilder sb = new StringBuilder();
            List<String> data = this.f33017ac.getData();
            for (int i2 = 0; i2 < data.size(); i2++) {
                sb.append(data.get(i2));
            }
            uploadInfo.setFilePath(C10680c.m36270q(sb.toString()));
        } else if (i == 23504) {
            uploadInfo.setTagIds(this.f33012X);
            uploadInfo.setTalkBean(this.f33013Y);
            File file3 = new File(this.f33005Q);
            uploadInfo.setSuffix(file3.getName().substring(file3.getName().lastIndexOf(".")));
        }
        uploadInfo.setHash(str);
        uploadInfo.setStatus(4);
        uploadInfo.setUploadType(this.f33004P);
        C10722v.m36055a("视频信息：" + uploadInfo.print());
        return uploadInfo;
    }

    /* renamed from: a */
    public boolean m39004a() {
        if (this.f33016ab.size() > 100) {
            this.f33016ab.clear();
        }
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = stackTraceElement.getFileName() + stackTraceElement.getLineNumber();
        Long l = this.f33016ab.get(str);
        long currentTimeMillis = System.currentTimeMillis();
        this.f33016ab.put(str, Long.valueOf(currentTimeMillis));
        if (l == null) {
            l = 0L;
        }
        long longValue = currentTimeMillis - l.longValue();
        return 0 < longValue && longValue < 500;
    }

    /* renamed from: b */
    private void m38984b() {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29232bv, LocalBean.class).m41254a(4).m41253a(new C98582());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$2 */
    /* loaded from: classes4.dex */
    public class C98582 extends RequestCallback<LocalBean> {
        C98582() {
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<LocalBean> baseModel2, boolean z) {
            EditUploadInfoActivity.this.hideWaitingDialog();
            EditUploadInfoActivity editUploadInfoActivity = EditUploadInfoActivity.this;
            editUploadInfoActivity.hideKeyBoard(editUploadInfoActivity);
            EditUploadInfoActivity.this.f33007S = baseModel2.dataList;
            C11066m.m34813a(EditUploadInfoActivity.this, LocalBean.class).m34805a(EditUploadInfoActivity.this.f33007S).m34809a($$Lambda$EditUploadInfoActivity$2$CbAqNN2Lg9t4_ChpfDvSDgVDyzE.INSTANCE).m34807a(new C11066m.AbstractC11070c() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$2$9p52NsWmu9vClt2X8-B44viKr1I
                @Override // com.one.cucumber.widget.C11066m.AbstractC11070c
                public final void onItemClick(Object obj, int i) {
                    EditUploadInfoActivity.C98582.this.m38965a((LocalBean) obj, i);
                }
            }).m34808a(new C11066m.AbstractC11069b() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$2$JefmwzVnuje5QTJ2gKE8oA0OdVo
                @Override // com.one.cucumber.widget.C11066m.AbstractC11069b
                public final void dismiss() {
                    EditUploadInfoActivity.C98582.this.m38966a();
                }
            }).m34812a(EditUploadInfoActivity.this.findViewById(C8607R.C8610id.view_root));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m38964a(LocalBean localBean, TextView textView) {
            textView.setText(localBean.getLocalName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38965a(LocalBean localBean, int i) {
            EditUploadInfoActivity.this.f33010V = localBean;
            EditUploadInfoActivity.this.f33025o.setText(localBean.getLocalName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38966a() {
            EditUploadInfoActivity.this.f33010V = null;
            EditUploadInfoActivity.this.f33025o.setText("");
        }
    }

    /* renamed from: c */
    private void m38978c() {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29336dt, ChargeBean.class).m41254a(1).m41253a(new C98593());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$3 */
    /* loaded from: classes4.dex */
    public class C98593 extends RequestCallback<ChargeBean> {
        C98593() {
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<ChargeBean> baseModel2, boolean z) {
            EditUploadInfoActivity.this.hideWaitingDialog();
            EditUploadInfoActivity editUploadInfoActivity = EditUploadInfoActivity.this;
            editUploadInfoActivity.hideKeyBoard(editUploadInfoActivity);
            EditUploadInfoActivity.this.f33008T = baseModel2.dataList;
            C11066m.m34813a(EditUploadInfoActivity.this, ChargeBean.class).m34805a(EditUploadInfoActivity.this.f33008T).m34809a($$Lambda$EditUploadInfoActivity$3$RGff5TazSrhIxfsF2hutBD5f18c.INSTANCE).m34807a(new C11066m.AbstractC11070c() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$3$BVRLI21rpXcRpU-TPyQpp9jNdLI
                @Override // com.one.cucumber.widget.C11066m.AbstractC11070c
                public final void onItemClick(Object obj, int i) {
                    EditUploadInfoActivity.C98593.this.m38962a((ChargeBean) obj, i);
                }
            }).m34808a(new C11066m.AbstractC11069b() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$3$4KIDjLfMDCrSZjwnb4_u6ufg9aU
                @Override // com.one.cucumber.widget.C11066m.AbstractC11069b
                public final void dismiss() {
                    EditUploadInfoActivity.C98593.this.m38963a();
                }
            }).m34812a(EditUploadInfoActivity.this.findViewById(C8607R.C8610id.view_root));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m38961a(ChargeBean chargeBean, TextView textView) {
            textView.setText(chargeBean.getPackageName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38962a(ChargeBean chargeBean, int i) {
            EditUploadInfoActivity.this.f33011W = chargeBean;
            EditUploadInfoActivity.this.f32991C.setText(chargeBean.getPackageName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38963a() {
            EditUploadInfoActivity.this.f33011W = null;
            EditUploadInfoActivity.this.f32991C.setText("");
        }
    }

    /* renamed from: a */
    private void m38985a(List<String> list) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (this.f33004P == 23501 && l.getIsUper() == 1 && this.f33011W != null) {
            C8940b.m41305b(C8915i.f29307dQ).m41250a(TopicDb.COLUMN_NAME_USERID, Long.valueOf(l.getUserId())).m41253a(new C98604(list));
        } else {
            m38979b(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$4 */
    /* loaded from: classes4.dex */
    public class C98604 extends RequestCallback<String> {

        /* renamed from: a */
        final /* synthetic */ List f33042a;

        C98604(List list) {
            this.f33042a = list;
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
            EditUploadInfoActivity.this.m38979b(this.f33042a);
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onFail(BaseModel2<String> baseModel2, Throwable th) {
            super.onFail(baseModel2, th);
            EditUploadInfoActivity.this.f33015aa = false;
            final C11019c cVar = new C11019c(EditUploadInfoActivity.this);
            cVar.setWidth(-2);
            cVar.m35009a(C8607R.C8611layout.pop_hint);
            cVar.m35007a(C8607R.C8610id.tv_content, baseModel2.msg);
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$4$R4cWi7JIMiOE2PxNcah5mJI06e4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditUploadInfoActivity.C98604.m38960a(C11019c.this, view);
                }
            }, C8607R.C8610id.iv_close);
            cVar.showAtLocation(EditUploadInfoActivity.this.getWindow().getDecorView(), 17, 0, 0);
            EditUploadInfoActivity.this.hideWaitingDialog();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m38960a(C11019c cVar, View view) {
            if (view.getId() == C8607R.C8610id.iv_close) {
                cVar.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38979b(List<String> list) {
        C8866a.m41471a().execute(new RunnableC9863a(list, new AbstractC9865c() { // from class: com.one.cucumber.ui.mine.EditUploadInfoActivity.5
            @Override // com.one.cucumber.p292ui.mine.EditUploadInfoActivity.AbstractC9865c
            /* renamed from: a */
            public void mo38958a(final String str, final List<String> list2) {
                C10722v.m36055a("文件hash校验：" + str);
                C8940b.m41306a(C8915i.f29153aV, String.class).m41250a(C17720u.f56305ac, str).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.EditUploadInfoActivity.5.1
                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                        C10722v.m36055a("可以上传文件");
                        EditUploadInfoActivity.this.m38987a(str, list2);
                    }

                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                        super.onFail(baseModel2, th);
                        EditUploadInfoActivity.this.hideWaitingDialog();
                        EditUploadInfoActivity.this.f33015aa = false;
                        EditUploadInfoActivity.this.f33027q.setTextColor(EditUploadInfoActivity.this.getResources().getColor(C8607R.color.dd_title));
                        C10722v.m36055a("该文件已上传");
                        C10650ay.m36472a(C8607R.string.video_upload_by_other);
                        C10722v.m36055a("验证错误：" + th.getMessage());
                    }
                });
            }
        }));
    }

    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$e */
    /* loaded from: classes4.dex */
    public static class RunnableC9867e implements Runnable {

        /* renamed from: a */
        private Context f33053a;

        /* renamed from: b */
        private List<String> f33054b;

        /* renamed from: c */
        private AbstractC9864b f33055c;

        /* renamed from: d */
        private int f33056d = 10;

        /* renamed from: e */
        private int f33057e = 10;

        RunnableC9867e(Context context, List<String> list, AbstractC9864b bVar) {
            this.f33053a = context;
            this.f33054b = list;
            this.f33055c = bVar == null ? new AbstractC9864b() { // from class: com.one.cucumber.ui.mine.EditUploadInfoActivity.e.1
                @Override // com.one.cucumber.p292ui.mine.EditUploadInfoActivity.AbstractC9864b
                /* renamed from: b */
                protected void mo38952b(SplitFileInfo splitFileInfo) {
                    C1002b.m70380c("文件分割结束：%s", splitFileInfo);
                }
            } : bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SplitFileInfo splitFileInfo;
            List<String> list = this.f33054b;
            if (list == null || list.size() <= 1) {
                List<String> list2 = this.f33054b;
                String str = (list2 == null || list2.size() <= 0) ? "" : this.f33054b.get(0);
                int i = NetUtils.getNetworkState(this.f33053a) == 1 ? this.f33056d : this.f33057e;
                String str2 = this.f33053a.getExternalFilesDir(null).getAbsolutePath() + "/VideoUpload/" + System.currentTimeMillis() + "/";
                float a = C10722v.m36060a(str);
                if (!new File(str).exists()) {
                    C10722v.m36055a("文件不存在，结束切割");
                    SplitFileInfo splitFileInfo2 = new SplitFileInfo();
                    AbstractC9864b bVar = this.f33055c;
                    bVar.mo38952b(bVar.mo38959a(splitFileInfo2));
                    return;
                }
                float f = i;
                if (a > f) {
                    splitFileInfo = C10722v.m36058a(str, str2, ((int) (a / f)) + 1);
                } else {
                    splitFileInfo = C10722v.m36058a(str, str2, 1);
                }
                AbstractC9864b bVar2 = this.f33055c;
                bVar2.mo38952b(bVar2.mo38959a(splitFileInfo));
                return;
            }
            SplitFileInfo splitFileInfo3 = new SplitFileInfo();
            ArrayList<SplitFileInfo.Block> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < this.f33054b.size(); i2++) {
                if (!TextUtils.isEmpty(this.f33054b.get(i2))) {
                    SplitFileInfo.Block block = new SplitFileInfo.Block();
                    block.setBlockPath(this.f33054b.get(i2));
                    arrayList.add(block);
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList.get(i3).setIndex(i3);
                arrayList.get(i3).setCount(arrayList.size());
            }
            splitFileInfo3.setOriFileSize(arrayList.size());
            splitFileInfo3.setBlockPathList(arrayList);
            splitFileInfo3.setBlock(false);
            splitFileInfo3.setBlockDir(this.f33053a.getExternalFilesDir(null).getAbsolutePath() + "/VideoUpload/" + System.currentTimeMillis() + "/");
            AbstractC9864b bVar3 = this.f33055c;
            bVar3.mo38952b(bVar3.mo38959a(splitFileInfo3));
        }

        /* renamed from: a */
        public void m38953a(int i, int i2) {
            if (i <= 10) {
                i = 10;
            }
            if (i2 <= 10) {
                i2 = 10;
            }
            this.f33056d = i;
            this.f33057e = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$b */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC9864b {
        /* renamed from: a */
        protected SplitFileInfo mo38959a(SplitFileInfo splitFileInfo) {
            return splitFileInfo;
        }

        /* renamed from: b */
        protected abstract void mo38952b(SplitFileInfo splitFileInfo);

        AbstractC9864b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$a */
    /* loaded from: classes4.dex */
    public static class RunnableC9863a implements Runnable {

        /* renamed from: a */
        private List<String> f33048a;

        /* renamed from: b */
        private AbstractC9865c f33049b;

        RunnableC9863a(List<String> list, AbstractC9865c cVar) {
            this.f33048a = list;
            this.f33049b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<String> arrayList = new ArrayList();
            for (String str : this.f33048a) {
                File file = new File(str);
                if (file.exists()) {
                    arrayList.add(C11990a.m31853b(file));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            for (String str2 : arrayList) {
                sb.append(str2);
            }
            this.f33049b.mo38958a(C10680c.m36270q(sb.toString()), this.f33048a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.mine.EditUploadInfoActivity$d */
    /* loaded from: classes4.dex */
    public class C9866d extends BaseQuickAdapter<String, BaseViewHolder> implements AbstractC9253b {

        /* renamed from: b */
        private long f33051b;

        /* renamed from: c */
        private ItemTouchHelper f33052c;

        public C9866d(int i, ItemTouchHelper itemTouchHelper) {
            super(i);
            this.f33052c = itemTouchHelper;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @SuppressLint({"ClickableViewAccessibility"})
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, final String str) {
            ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_pic);
            baseViewHolder.setVisible(C8607R.C8610id.iv_select, EditUploadInfoActivity.this.f33003O == 2001);
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(C8607R.C8609drawable.add_pic);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                baseViewHolder.setVisible(C8607R.C8610id.iv_select, false);
            } else {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Glide.with(EditUploadInfoActivity.this.getmContext()).load(str).into(imageView);
            }
            baseViewHolder.getView(C8607R.C8610id.iv_select).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$d$BwNgjBG3nurKP4EgWPPOPbnefr4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditUploadInfoActivity.C9866d.this.m38956a(baseViewHolder, view);
                }
            });
            if (EditUploadInfoActivity.this.f33003O == 2001) {
                baseViewHolder.getView(C8607R.C8610id.root).setOnTouchListener(new View.OnTouchListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$EditUploadInfoActivity$d$9OnZPW-IRWB_0dC8U82gkHBxpWY
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        boolean a;
                        a = EditUploadInfoActivity.C9866d.this.m38954a(str, baseViewHolder, view, motionEvent);
                        return a;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38956a(BaseViewHolder baseViewHolder, View view) {
            EditUploadInfoActivity.this.f33017ac.remove(baseViewHolder.getAdapterPosition());
            if (EditUploadInfoActivity.this.f33017ac.getData().size() < 9 && !EditUploadInfoActivity.this.f33017ac.getData().contains("")) {
                EditUploadInfoActivity.this.f33017ac.addData((BaseQuickAdapter) "");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ boolean m38954a(String str, BaseViewHolder baseViewHolder, View view, MotionEvent motionEvent) {
            if (!EditUploadInfoActivity.this.f33018ad) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            return false;
                        }
                    } else if (System.currentTimeMillis() - this.f33051b <= 100 || TextUtils.isEmpty(str)) {
                        return false;
                    } else {
                        this.f33052c.startDrag(baseViewHolder);
                        return false;
                    }
                }
                this.f33051b = 0L;
                return false;
            }
            this.f33051b = System.currentTimeMillis();
            return false;
        }

        @Override // com.one.cucumber.main.channel.AbstractC9253b
        /* renamed from: a */
        public void mo38957a(int i, int i2) {
            String str = (String) this.mData.get(i);
            if (!TextUtils.isEmpty((CharSequence) this.mData.get(i2))) {
                this.mData.remove(i);
                this.mData.add(i2, str);
                notifyItemMoved(i, i2);
            }
        }
    }
}
