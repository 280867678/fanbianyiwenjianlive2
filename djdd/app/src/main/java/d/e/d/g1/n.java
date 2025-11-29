package d.e.d.g1;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.bean.SHARE_MEDIA;
import d.e.b.g.f;
import d.e.b.g.k;
import d.e.b.g.q;
import d.e.d.h1.e;
import d.e.d.o;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: UGCSubmitFragment.java */
/* loaded from: classes.dex */
public class n extends e implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    private static final String I0 = "UGCSubmitFragment";
    private EditText B0;
    private EditText C0;
    private RadioGroup D0;
    private View E0;
    private TextView F0;
    private ProgressBar G0;
    private int H0 = 2;

    /* compiled from: UGCSubmitFragment.java */
    /* loaded from: classes.dex */
    class a implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RadioButton f8558a;

        a(RadioButton radioButton) {
            this.f8558a = radioButton;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i2) {
            switch (i2) {
                case R.id.rb_cr_1 /* 2131297028 */:
                    if (q.k().f8059c.h()) {
                        n.this.H0 = 5;
                        return;
                    }
                    this.f8558a.setChecked(true);
                    n.this.E0();
                    return;
                case R.id.rb_cr_2 /* 2131297029 */:
                    n.this.H0 = 2;
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: UGCSubmitFragment.java */
    /* loaded from: classes.dex */
    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            d.e.b.a.CurSongName = n.this.B0.getText().toString();
        }
    }

    /* compiled from: UGCSubmitFragment.java */
    /* loaded from: classes.dex */
    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            d.e.b.a.CurSongDesc = n.this.C0.getText().toString();
        }
    }

    public n() {
        this.f0 = k0.b((int) R.string.ugc_post_finish);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f(k0.b((int) R.string.ugc_original_title));
        dVar.d(k0.b((int) R.string.ugc_original_tips));
        dVar.G0();
        dVar.a(h(), n.class.getSimpleName());
    }

    private int h(int i2) {
        for (int i3 = 0; i3 < d.e.b.a.ChnList.size(); i3++) {
            if (d.e.b.a.ChnList.get(i3).f3607a == i2) {
                return i3;
            }
        }
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.tv_only_upload) {
            switch (id) {
                case R.id.tv_share_qq_btn /* 2131297457 */:
                    a(SHARE_MEDIA.QQ);
                    return;
                case R.id.tv_share_qqzone_btn /* 2131297458 */:
                    a(SHARE_MEDIA.QZONE);
                    return;
                case R.id.tv_share_weixin_btn /* 2131297459 */:
                    a(SHARE_MEDIA.WEIXIN);
                    return;
                case R.id.tv_share_wxcircle_btn /* 2131297460 */:
                    a(SHARE_MEDIA.WEIXIN_CIRCLE);
                    return;
                default:
                    return;
            }
        } else {
            a((SHARE_MEDIA) null);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (i2 >= 0 && i2 < d.e.b.a.ChnList.size()) {
            d.e.b.a.CurChnId = d.e.b.a.ChnList.get(i2).f3607a;
            d.e.b.a.CurChnName = d.e.b.a.ChnList.get(i2).f3608b;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_ugc_submit_song;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    private void e(View view) {
        Spinner spinner = (Spinner) view.findViewById(R.id.spinner_choose_channel);
        ArrayAdapter arrayAdapter = new ArrayAdapter((Context) App.d(), 17367048, d.e.b.a.ChnList);
        arrayAdapter.setDropDownViewResource(17367049);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(this);
        int i2 = d.e.b.a.CurChnId;
        if (i2 == 0) {
            spinner.setSelection(0);
        } else {
            spinner.setSelection(h(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        this.E0 = view.findViewById(R.id.state_loading);
        this.F0 = (TextView) view.findViewById(R.id.tv_progress);
        this.G0 = (ProgressBar) view.findViewById(R.id.pb_progress);
        this.B0 = (EditText) view.findViewById(R.id.et_upload_title);
        this.C0 = (EditText) view.findViewById(R.id.et_upload_info);
        String b2 = f.b().b("UGC", "UserUploadClaimInfo", k0.b((int) R.string.default_user_upload_claim_info));
        if (b2 != null) {
            this.C0.setHint(b2);
        }
        this.D0 = (RadioGroup) view.findViewById(R.id.rg_copyright);
        this.D0.setOnCheckedChangeListener(new a((RadioButton) view.findViewById(R.id.rb_cr_2)));
        this.B0.setText(d.e.b.a.CurSongName);
        if (k0.e(d.e.b.a.CurSongName)) {
            this.B0.setText(d.e.b.a.CurSelUploadSong.f3688b);
        }
        this.B0.addTextChangedListener(new b());
        if (!k0.e(d.e.b.a.CurSongDesc)) {
            this.C0.setText(d.e.b.a.CurSongDesc);
        }
        this.C0.addTextChangedListener(new c());
        view.findViewById(R.id.tv_only_upload).setOnClickListener(this);
        view.findViewById(R.id.tv_share_weixin_btn).setOnClickListener(this);
        view.findViewById(R.id.tv_share_wxcircle_btn).setOnClickListener(this);
        view.findViewById(R.id.tv_share_qq_btn).setOnClickListener(this);
        view.findViewById(R.id.tv_share_qqzone_btn).setOnClickListener(this);
    }

    private void a(SHARE_MEDIA share_media) {
        int i2;
        if (q.k().f8059c.f3725i < 5) {
            n0.a(n0.e.Warning, g.TIP_NO_UPLOAD_ACCESS);
        } else if (q.k().h()) {
            n0.b(n0.e.Warning, g.TIP_USERNAME_IS_ILLEGAL);
        } else if (q.k().f8059c.f3726j < 1) {
            n0.a(g.TIP_HAS_NO_UPLOAD_LEFT);
        } else if (d.e.b.a.CurSelUploadSong == null) {
            o.a(b(), d.e.b.a.CurTabIdx, 3);
        } else {
            if (q.k().f8059c.u != 0) {
                i2 = q.k().f8059c.u;
            } else if (q.k().f8059c.h()) {
                i2 = f.b().a("UserUpload", "AuMaxFileSize", 200);
            } else {
                i2 = f.b().a("UserUpload", "MaxFileSize", 150);
            }
            if (com.duoduo.util.o.e(new File(d.e.b.a.CurSelUploadSong.F)) > i2 * 1024 * 1024) {
                n0.a(String.format(k0.b((int) R.string.ugc_post_size_limit), Integer.valueOf(i2)));
                return;
            }
            int i3 = d.e.b.a.CurChnId;
            if (i3 == 0) {
                n0.a(k0.b((int) R.string.ugc_sel_post_channel));
            } else if (i3 != 109 || d.e.b.a.CurSelUploadSong.f3695i <= 120) {
                String obj = this.B0.getText().toString();
                String obj2 = this.C0.getText().toString();
                if (k0.e(obj) || obj.trim().length() < 2 || obj.trim().length() > 40) {
                    n0.b(n0.e.Warning, k0.b((int) R.string.ugc_post_desc_tips));
                } else if (k0.e(obj2) || obj2.trim().length() < 10 || obj2.trim().length() > 1000) {
                    n0.b(n0.e.Warning, k0.b((int) R.string.ugc_post_desc_tips));
                    this.C0.setHint(k0.b((int) R.string.ugc_post_desc_tips));
                } else if (k0.c(obj)) {
                    n0.c("歌曲名不能包含\\/:*?\"<>|");
                } else if (k0.d(obj)) {
                    n0.c(g.TIP_TITLE_IS_ILLEGAL);
                } else if (k0.d(obj2)) {
                    n0.c(g.TIP_DESC_IS_ILLEGAL);
                } else if (this.H0 == 0) {
                    n0.b(n0.e.Warning, k0.b((int) R.string.ugc_sel_copyright));
                } else {
                    HashMap hashMap = new HashMap();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(d.e.b.e.c.NAME, obj);
                        jSONObject.put("Artist", "");
                        jSONObject.put("Desc", obj2);
                        jSONObject.put("ChId", d.e.b.a.CurChnId);
                        jSONObject.put("ChName", d.e.b.a.CurChnName);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(100);
                        jSONObject.put("Tids", jSONArray);
                        jSONObject.put("UserId", q.k().f8059c.f3717a);
                        jSONObject.put("User", q.k().f8059c.f3720d.trim());
                        jSONObject.put("UserIcon", q.k().f8059c.f3723g);
                        jSONObject.put("CRType", this.H0);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    hashMap.put("data", com.duoduo.util.s0.c.h(jSONObject.toString()));
                    HashMap hashMap2 = new HashMap();
                    if (d.e.b.a.CurUploadType == 2) {
                        File file = new File(d.e.b.a.CurSelUploadSong.F);
                        try {
                            if (file.exists()) {
                                hashMap2.put("FileData", file);
                            } else {
                                return;
                            }
                        } catch (SecurityException unused) {
                            return;
                        }
                    }
                    if (d.e.b.a.CurCoverType == 2) {
                        File file2 = new File(d.e.b.a.CurSelCover.f3629c);
                        try {
                            if (file2.exists()) {
                                hashMap2.put("CoverData", file2);
                            } else {
                                return;
                            }
                        } catch (SecurityException unused2) {
                            return;
                        }
                    }
                    d.e.b.a.IsUploading = true;
                    com.duoduo.util.q.c(d.e.b.c.A(), hashMap, hashMap2, new d(d.e.b.a.CurSelUploadSong, share_media, obj));
                    this.E0.setVisibility(0);
                }
            } else {
                n0.a("铃声频道的歌曲不能超过120秒");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UGCSubmitFragment.java */
    /* loaded from: classes.dex */
    public class d implements com.duoduo.util.w0.c {

        /* renamed from: a  reason: collision with root package name */
        int f8562a = 0;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r f8563b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SHARE_MEDIA f8564c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f8565d;

        d(r rVar, SHARE_MEDIA share_media, String str) {
            this.f8563b = rVar;
            this.f8564c = share_media;
            this.f8565d = str;
        }

        @Override // com.duoduo.util.w0.c
        public void a(IOException iOException) {
            n.this.E0.setVisibility(8);
            d.e.b.a.IsUploading = false;
            if (this.f8562a > 95) {
                k.a().d("UGCSub" + q.k().f8059c.f3717a, this.f8563b.F);
                n0.b(n0.e.Success, k0.b((int) R.string.mine_post_suc_tips));
                d.e.b.a.CurSelUploadSong = null;
                d.e.b.a.CurSelCover = null;
                d.e.b.a.CurSongName = "";
                d.e.b.a.CurSongDesc = "";
                d.e.b.a.CurChnId = 0;
                d.e.b.a.CurChnName = "";
                q.k().f8059c.f3726j--;
                o.a(n.this.b(), d.e.b.a.CurTabIdx, 3);
                return;
            }
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.lyric_post_fail_tips), iOException.getMessage()));
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, String str) {
            d.e.b.a.IsUploading = false;
            String e2 = com.duoduo.util.s0.c.e(str);
            try {
                JSONObject jSONObject = new JSONObject(e2);
                if (jSONObject.optInt("RetCode") == 200) {
                    k.a().d("UGCSub" + q.k().f8059c.f3717a, this.f8563b.F);
                    n0.b(n0.e.Success, k0.b((int) R.string.mine_post_suc_tips));
                    d.e.b.a.CurSelUploadSong = null;
                    d.e.b.a.CurSelCover = null;
                    d.e.b.a.CurSongName = "";
                    d.e.b.a.CurSongDesc = "";
                    d.e.b.a.CurChnId = 0;
                    d.e.b.a.CurChnName = "";
                    v vVar = q.k().f8059c;
                    vVar.f3726j--;
                    if (this.f8564c != null) {
                        d.e.d.d1.b.a((Activity) n.this.b(), jSONObject.getInt("Id"), this.f8565d, this.f8564c);
                    }
                    o.a(n.this.b(), d.e.b.a.CurTabIdx, 3);
                } else {
                    n0.b(n0.e.Error, k0.b((int) R.string.lyric_post_fail) + e2);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                com.duoduo.util.v0.a.a(n.I0, "未知错误：" + str);
                n0.b(n0.e.Error, k0.b((int) R.string.unknown_err) + str);
            }
            n.this.E0.setVisibility(8);
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, int i3) {
            double d2 = i2;
            double d3 = i3;
            Double.isNaN(d2);
            Double.isNaN(d3);
            this.f8562a = (int) ((d2 / d3) * 100.0d);
            String format = String.format(k0.b((int) R.string.mine_post_prog_tips), com.duoduo.util.c.b(i2), com.duoduo.util.c.b(i3), Integer.valueOf(this.f8562a));
            com.duoduo.util.v0.a.b(n.I0, "" + this.f8562a);
            n.this.G0.setProgress((i2 * 100) / i3);
            n.this.F0.setText(format);
        }
    }
}
