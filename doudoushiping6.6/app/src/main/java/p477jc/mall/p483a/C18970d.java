package p477jc.mall.p483a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tinodesdk.model.JCPayTypeData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: jc.mall.a.d */
/* loaded from: classes.dex */
public class C18970d extends BaseAdapter {

    /* renamed from: a */
    public JSONArray f59587a;

    /* renamed from: b */
    public Context f59588b;

    /* renamed from: c */
    public LayoutInflater f59589c;

    /* renamed from: d */
    public boolean f59590d;

    /* renamed from: e */
    public int f59591e;

    public C18970d(JSONArray jSONArray, Context context, boolean z, int i) {
        this.f59590d = false;
        this.f59591e = 1;
        this.f59587a = jSONArray;
        this.f59591e = i;
        this.f59588b = context;
        this.f59590d = z;
        this.f59589c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f59587a.length();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        try {
            return this.f59587a.getJSONObject(i);
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        JSONObject jSONObject;
        String str;
        if (view == null) {
            view = this.f59589c.inflate(C1528R.C1532layout.ui_item_paytypes, (ViewGroup) null);
        }
        ImageView imageView = (ImageView) view.findViewById(C1528R.C1531id.iv_logo);
        TextView textView = (TextView) view.findViewById(C1528R.C1531id.tv_item);
        try {
            jSONObject = (JSONObject) getItem(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (jSONObject != null) {
            if (this.f59591e != 1) {
                if (!jSONObject.isNull("benefitWayName")) {
                    str = jSONObject.getString("benefitWayName");
                    JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(str);
                    textView.setText("" + payTypeByPayWayName.getName());
                    imageView.setBackgroundResource(payTypeByPayWayName.getRes_id());
                    imageView.setEnabled(this.f59590d);
                    view.setEnabled(this.f59590d);
                }
                str = "";
                JCPayTypeData payTypeByPayWayName2 = JCUIInterface.getPayTypeByPayWayName(str);
                textView.setText("" + payTypeByPayWayName2.getName());
                imageView.setBackgroundResource(payTypeByPayWayName2.getRes_id());
                imageView.setEnabled(this.f59590d);
                view.setEnabled(this.f59590d);
            } else if (jSONObject.isNull("name")) {
                str = "";
                JCPayTypeData payTypeByPayWayName22 = JCUIInterface.getPayTypeByPayWayName(str);
                textView.setText("" + payTypeByPayWayName22.getName());
                imageView.setBackgroundResource(payTypeByPayWayName22.getRes_id());
                imageView.setEnabled(this.f59590d);
                view.setEnabled(this.f59590d);
            } else {
                str = jSONObject.getString("name");
                JCPayTypeData payTypeByPayWayName222 = JCUIInterface.getPayTypeByPayWayName(str);
                textView.setText("" + payTypeByPayWayName222.getName());
                imageView.setBackgroundResource(payTypeByPayWayName222.getRes_id());
                imageView.setEnabled(this.f59590d);
                view.setEnabled(this.f59590d);
            }
            e.printStackTrace();
        }
        return view;
    }
}
