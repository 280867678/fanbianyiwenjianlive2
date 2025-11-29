package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.util.PriorityMapping;

/* loaded from: classes.dex */
public class AlarmManagerScheduler implements WorkScheduler {

    /* renamed from: a */
    public final Context f13557a;

    /* renamed from: b */
    public final EventStore f13558b;

    /* renamed from: c */
    public AlarmManager f13559c;

    /* renamed from: d */
    public final SchedulerConfig f13560d;

    /* renamed from: e */
    public final Clock f13561e;

    public AlarmManagerScheduler(Context context, EventStore eventStore, Clock clock, SchedulerConfig schedulerConfig) {
        this(context, eventStore, (AlarmManager) context.getSystemService("alarm"), clock, schedulerConfig);
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m30979a(Intent intent) {
        return PendingIntent.getBroadcast(this.f13557a, 0, intent, 536870912) != null;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    /* renamed from: a */
    public void mo30932a(TransportContext transportContext, int i) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", transportContext.mo31046b());
        builder.appendQueryParameter("priority", String.valueOf(PriorityMapping.m30821a(transportContext.mo31044d())));
        if (transportContext.mo31045c() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(transportContext.mo31045c(), 0));
        }
        Intent intent = new Intent(this.f13557a, AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i);
        if (m30979a(intent)) {
            Logging.m30997a("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", transportContext);
            return;
        }
        long a = this.f13558b.mo30895a(transportContext);
        long a2 = this.f13560d.m30968a(transportContext.mo31044d(), a, i);
        Logging.m30995a("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", transportContext, Long.valueOf(a2), Long.valueOf(a), Integer.valueOf(i));
        this.f13559c.set(3, this.f13561e.mo30823a() + a2, PendingIntent.getBroadcast(this.f13557a, 0, intent, 0));
    }

    @VisibleForTesting
    public AlarmManagerScheduler(Context context, EventStore eventStore, AlarmManager alarmManager, Clock clock, SchedulerConfig schedulerConfig) {
        this.f13557a = context;
        this.f13558b = eventStore;
        this.f13559c = alarmManager;
        this.f13561e = clock;
        this.f13560d = schedulerConfig;
    }
}
