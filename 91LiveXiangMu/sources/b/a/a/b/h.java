package b.a.a.b;

import android.content.Context;
import android.util.Log;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.j256.ormlite.stmt.DeleteBuilder;
import com.j256.ormlite.stmt.Where;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class h<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Dao<T, Integer> f34a;

    /* renamed from: b  reason: collision with root package name */
    public final d f35b;

    public h(Context context, Class<T> cls) {
        this.f35b = d.a(context.getApplicationContext());
        this.f34a = this.f35b.getDao(cls);
    }

    public List<T> a() {
        try {
            return this.f34a.queryForAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean a(T t) {
        int i;
        try {
            i = this.f34a.create(t);
        } catch (SQLException e) {
            e.printStackTrace();
            i = 0;
        }
        return i > 0;
    }

    public boolean a(Map<String, Object> map) {
        DeleteBuilder<T, Integer> deleteBuilder = this.f34a.deleteBuilder();
        Where<T, Integer> where = deleteBuilder.where();
        try {
            where.isNotNull(DatabaseFieldConfigLoader.FIELD_NAME_ID);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                where.and().eq(entry.getKey(), entry.getValue());
            }
            return deleteBuilder.delete() > 0;
        } catch (SQLException e) {
            Log.e("OrmLiteDao", "delete error,delete line:0", e);
            return false;
        }
    }
}
