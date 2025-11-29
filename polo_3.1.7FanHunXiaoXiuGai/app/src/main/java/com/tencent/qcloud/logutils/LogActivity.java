package com.tencent.qcloud.logutils;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LogActivity extends AppCompatActivity {
    public static String TAG = LogActivity.class.getSimpleName();
    public static C3469c customerAdapter;
    public ListView listView;
    public Handler mainHandler = new Handler(Looper.getMainLooper());

    /* renamed from: com.tencent.qcloud.logutils.LogActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC3467a implements View.OnClickListener {
        public View$OnClickListenerC3467a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LogActivity.this.finish();
        }
    }

    /* renamed from: com.tencent.qcloud.logutils.LogActivity$b */
    /* loaded from: classes2.dex */
    public class RunnableC3468b implements Runnable {
        public RunnableC3468b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Bundle extras = LogActivity.this.getIntent().getExtras();
            if (extras != null) {
                LogActivity.this.initItems(extras.getString(LogServer.FILE_PARENT_PATH_KEY, null), extras.getStringArrayList(LogServer.FILE_NAME_KEY));
            }
        }
    }

    /* renamed from: com.tencent.qcloud.logutils.LogActivity$c */
    /* loaded from: classes2.dex */
    public class C3469c extends BaseAdapter {

        /* renamed from: b */
        public List<String> f10370b = new ArrayList(20);

        /* renamed from: c */
        public String f10371c;

        /* renamed from: com.tencent.qcloud.logutils.LogActivity$c$a */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC3470a implements View.OnClickListener {
            public View$OnClickListenerC3470a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C3469c.this.m12398a(C3469c.this.f10371c + File.separator + ((TextView) view).getText().toString().trim());
            }
        }

        public C3469c() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f10370b.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.f10370b.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.tencent.qcloud.logutils.LogActivity] */
        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2;
            C3471d dVar;
            if (view == null) {
                dVar = new C3471d(null);
                view2 = LayoutInflater.from(LogActivity.this).inflate(C3474R.C3477layout.item_log, (ViewGroup) null, false);
                dVar.f10374a = (TextView) view2.findViewById(C3474R.C3476id.pathId);
                view2.setTag(dVar);
            } else {
                dVar = (C3471d) view.getTag();
                view2 = view;
            }
            dVar.f10374a.setText(this.f10370b.get(i));
            dVar.setViewOnClick(new View$OnClickListenerC3470a());
            return view2;
        }

        /* renamed from: a */
        public final void m12398a(String str) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(str));
            LogActivity.this.startActivity(Intent.createChooser(intent, "分享"));
        }
    }

    /* renamed from: com.tencent.qcloud.logutils.LogActivity$d */
    /* loaded from: classes2.dex */
    public static class C3471d {

        /* renamed from: a */
        public TextView f10374a;

        public C3471d() {
        }

        public void setViewOnClick(View.OnClickListener onClickListener) {
            this.f10374a.setOnClickListener(onClickListener);
        }

        public /* synthetic */ C3471d(View$OnClickListenerC3467a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initItems(String str, List<String> list) {
        if (list != null && str != null) {
            customerAdapter.f10371c = str;
            customerAdapter.f10370b.addAll(list);
            customerAdapter.notifyDataSetChanged();
        }
    }

    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        LogActivity.super.onCreate(bundle);
        setContentView(C3474R.C3477layout.activity_log);
        findViewById(C3474R.C3476id.backId).setOnClickListener(new View$OnClickListenerC3467a());
        this.listView = (ListView) findViewById(C3474R.C3476id.item_list);
        customerAdapter = new C3469c();
        this.mainHandler.postDelayed(new RunnableC3468b(), 30L);
        this.listView.setAdapter((ListAdapter) customerAdapter);
    }
}
