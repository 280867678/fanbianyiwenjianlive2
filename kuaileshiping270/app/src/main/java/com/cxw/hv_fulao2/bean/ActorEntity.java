package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ActorEntity {
    public final List<Actor> actors;
    public final int page;
    public final int total_results;

    /* loaded from: classes4.dex */
    public static final class Actor {
        public final int actor_collects;
        public final int actor_id;
        public final boolean actor_like;
        public final String actor_name;
        public final String actor_url;
        public final boolean actor_vip;
        public final int type;

        public Actor(int i, int i2, boolean z, String str, String str2, boolean z2, int i3) {
            C1907tw.OooO0o0(str, "actor_name");
            C1907tw.OooO0o0(str2, "actor_url");
            this.actor_collects = i;
            this.actor_id = i2;
            this.actor_like = z;
            this.actor_name = str;
            this.actor_url = str2;
            this.actor_vip = z2;
            this.type = i3;
        }

        public static /* synthetic */ Actor copy$default(Actor actor, int i, int i2, boolean z, String str, String str2, boolean z2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = actor.actor_collects;
            }
            if ((i4 & 2) != 0) {
                i2 = actor.actor_id;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                z = actor.actor_like;
            }
            boolean z3 = z;
            if ((i4 & 8) != 0) {
                str = actor.actor_name;
            }
            String str3 = str;
            if ((i4 & 16) != 0) {
                str2 = actor.actor_url;
            }
            String str4 = str2;
            if ((i4 & 32) != 0) {
                z2 = actor.actor_vip;
            }
            boolean z4 = z2;
            if ((i4 & 64) != 0) {
                i3 = actor.type;
            }
            return actor.copy(i, i5, z3, str3, str4, z4, i3);
        }

        public final int component1() {
            return this.actor_collects;
        }

        public final int component2() {
            return this.actor_id;
        }

        public final boolean component3() {
            return this.actor_like;
        }

        public final String component4() {
            return this.actor_name;
        }

        public final String component5() {
            return this.actor_url;
        }

        public final boolean component6() {
            return this.actor_vip;
        }

        public final int component7() {
            return this.type;
        }

        public final Actor copy(int i, int i2, boolean z, String str, String str2, boolean z2, int i3) {
            C1907tw.OooO0o0(str, "actor_name");
            C1907tw.OooO0o0(str2, "actor_url");
            return new Actor(i, i2, z, str, str2, z2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Actor)) {
                return false;
            }
            Actor actor = (Actor) obj;
            return this.actor_collects == actor.actor_collects && this.actor_id == actor.actor_id && this.actor_like == actor.actor_like && C1907tw.OooO00o(this.actor_name, actor.actor_name) && C1907tw.OooO00o(this.actor_url, actor.actor_url) && this.actor_vip == actor.actor_vip && this.type == actor.type;
        }

        public final int getActor_collects() {
            return this.actor_collects;
        }

        public final int getActor_id() {
            return this.actor_id;
        }

        public final boolean getActor_like() {
            return this.actor_like;
        }

        public final String getActor_name() {
            return this.actor_name;
        }

        public final String getActor_url() {
            return this.actor_url;
        }

        public final boolean getActor_vip() {
            return this.actor_vip;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            int i = ((this.actor_collects * 31) + this.actor_id) * 31;
            boolean z = this.actor_like;
            int i2 = 1;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (i + i3) * 31;
            String str = this.actor_name;
            int i6 = 0;
            int hashCode = (i5 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.actor_url;
            if (str2 != null) {
                i6 = str2.hashCode();
            }
            int i7 = (hashCode + i6) * 31;
            boolean z2 = this.actor_vip;
            if (!z2) {
                i2 = z2 ? 1 : 0;
            }
            return ((i7 + i2) * 31) + this.type;
        }

        public String toString() {
            return "Actor(actor_collects=" + this.actor_collects + ", actor_id=" + this.actor_id + ", actor_like=" + this.actor_like + ", actor_name=" + this.actor_name + ", actor_url=" + this.actor_url + ", actor_vip=" + this.actor_vip + ", type=" + this.type + ")";
        }
    }

    public ActorEntity(List<Actor> list, int i, int i2) {
        C1907tw.OooO0o0(list, "actors");
        this.actors = list;
        this.page = i;
        this.total_results = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActorEntity copy$default(ActorEntity actorEntity, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = actorEntity.actors;
        }
        if ((i3 & 2) != 0) {
            i = actorEntity.page;
        }
        if ((i3 & 4) != 0) {
            i2 = actorEntity.total_results;
        }
        return actorEntity.copy(list, i, i2);
    }

    public final List<Actor> component1() {
        return this.actors;
    }

    public final int component2() {
        return this.page;
    }

    public final int component3() {
        return this.total_results;
    }

    public final ActorEntity copy(List<Actor> list, int i, int i2) {
        C1907tw.OooO0o0(list, "actors");
        return new ActorEntity(list, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorEntity)) {
            return false;
        }
        ActorEntity actorEntity = (ActorEntity) obj;
        return C1907tw.OooO00o(this.actors, actorEntity.actors) && this.page == actorEntity.page && this.total_results == actorEntity.total_results;
    }

    public final List<Actor> getActors() {
        return this.actors;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTotal_results() {
        return this.total_results;
    }

    public int hashCode() {
        List<Actor> list = this.actors;
        return ((((list != null ? list.hashCode() : 0) * 31) + this.page) * 31) + this.total_results;
    }

    public String toString() {
        return "ActorEntity(actors=" + this.actors + ", page=" + this.page + ", total_results=" + this.total_results + ")";
    }
}
