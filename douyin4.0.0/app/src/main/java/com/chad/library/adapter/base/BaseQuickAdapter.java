package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapterModuleImp;
import com.chad.library.adapter.base.animation.AlphaInAnimation;
import com.chad.library.adapter.base.animation.BaseAnimation;
import com.chad.library.adapter.base.animation.ScaleInAnimation;
import com.chad.library.adapter.base.animation.SlideInBottomAnimation;
import com.chad.library.adapter.base.animation.SlideInLeftAnimation;
import com.chad.library.adapter.base.animation.SlideInRightAnimation;
import com.chad.library.adapter.base.diff.BrvahAsyncDiffer;
import com.chad.library.adapter.base.diff.BrvahAsyncDifferConfig;
import com.chad.library.adapter.base.diff.BrvahListUpdateCallback;
import com.chad.library.adapter.base.module.BaseDraggableModule;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.chad.library.adapter.base.module.BaseUpFetchModule;
import com.chad.library.adapter.base.module.DraggableModule;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.module.UpFetchModule;
import com.chad.library.adapter.base.p166g.BaseListenerImp;
import com.chad.library.adapter.base.p166g.GridSpanSizeLookup;
import com.chad.library.adapter.base.p166g.OnItemChildClickListener;
import com.chad.library.adapter.base.p166g.OnItemChildLongClickListener;
import com.chad.library.adapter.base.p166g.OnItemClickListener;
import com.chad.library.adapter.base.p166g.OnItemLongClickListener;
import com.chad.library.adapter.base.p169j.AdapterUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.C3158ac;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Annotations;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseQuickAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 ú\u0001*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u00042\u00020\u00052\u00020\u0006:\u0004ù\u0001ú\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0002J\u0016\u0010\u007f\u001a\u00020|2\u000e\b\u0001\u0010\u0080\u0001\u001a\u00030\u0081\u0001\"\u00020\bJ\u0017\u0010\u0082\u0001\u001a\u00020|2\u000e\b\u0001\u0010\u0080\u0001\u001a\u00030\u0081\u0001\"\u00020\bJ\u0019\u0010\u0083\u0001\u001a\u00020|2\b\b\u0001\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0084\u0001J\"\u0010\u0083\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0086\u0001J$\u0010\u0083\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\b2\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0016J\u001b\u0010\u0083\u0001\u001a\u00020|2\u0010\b\u0001\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0016J)\u0010\u0089\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J)\u0010\u008e\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J!\u0010\u008f\u0001\u001a\u00020|2\u0007\u0010\u0090\u0001\u001a\u00028\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010\u0092\u0001J\t\u0010\u0093\u0001\u001a\u00020|H\u0002J\u0012\u0010\u0094\u0001\u001a\u00020|2\u0007\u0010\u0095\u0001\u001a\u00020\bH\u0004J \u0010\u0096\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0097\u0001\u001a\u00028\u0000H$¢\u0006\u0003\u0010\u0098\u0001J1\u0010\u0096\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0097\u0001\u001a\u00028\u00002\u000f\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u0001H\u0014¢\u0006\u0003\u0010\u009c\u0001J)\u0010\u009d\u0001\u001a\u0004\u0018\u00018\u00012\f\u0010\u009e\u0001\u001a\u0007\u0012\u0002\b\u00030\u009f\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0002¢\u0006\u0003\u0010 \u0001J\u0019\u0010¡\u0001\u001a\u00028\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0014¢\u0006\u0003\u0010¢\u0001J#\u0010¡\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0014¢\u0006\u0003\u0010¥\u0001J\r\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u001aJ\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u001aJ\t\u0010¨\u0001\u001a\u00020\bH\u0014J\u0012\u0010©\u0001\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u000f\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0007J\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000QJ\u001e\u0010¬\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010\u009f\u00012\f\u0010\u009e\u0001\u001a\u0007\u0012\u0002\b\u00030\u009f\u0001H\u0002J\u001a\u0010\u00ad\u0001\u001a\u00028\u00002\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010®\u0001J\t\u0010¯\u0001\u001a\u00020\bH\u0016J\u0013\u0010°\u0001\u001a\u00030±\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0016J\u001c\u0010²\u0001\u001a\u0004\u0018\u00018\u00002\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010®\u0001J\u001a\u0010³\u0001\u001a\u00020\b2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0003\u0010´\u0001J\u0012\u0010µ\u0001\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0016J\t\u0010¶\u0001\u001a\u0004\u0018\u00010\\J\t\u0010·\u0001\u001a\u0004\u0018\u00010^J\t\u0010¸\u0001\u001a\u0004\u0018\u00010`J\t\u0010¹\u0001\u001a\u0004\u0018\u00010bJ\u001e\u0010º\u0001\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\b2\t\b\u0001\u0010»\u0001\u001a\u00020\bJ\u0007\u0010¼\u0001\u001a\u00020\u0014J\u0007\u0010½\u0001\u001a\u00020\u0014J\u0007\u0010¾\u0001\u001a\u00020\u0014J\u0012\u0010¿\u0001\u001a\u00020\u00142\u0007\u0010À\u0001\u001a\u00020\bH\u0014J\u0011\u0010Á\u0001\u001a\u00020|2\u0006\u0010m\u001a\u00020dH\u0016J \u0010Â\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010\u0092\u0001J0\u0010Â\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0085\u0001\u001a\u00020\b2\u000e\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u00010\nH\u0016¢\u0006\u0003\u0010Ã\u0001J\"\u0010Ä\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010¥\u0001J\"\u0010Å\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010¥\u0001J\u0011\u0010Æ\u0001\u001a\u00020|2\u0006\u0010m\u001a\u00020dH\u0016J!\u0010Ç\u0001\u001a\u00020|2\u0007\u0010\u0090\u0001\u001a\u00028\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010\u0092\u0001J\u0017\u0010È\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u0001H\u0016¢\u0006\u0003\u0010É\u0001J\u0017\u0010Ê\u0001\u001a\u00020|2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0084\u0001J\u0014\u0010Ê\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0017J\u0007\u0010Ë\u0001\u001a\u00020|J\u0007\u0010Ì\u0001\u001a\u00020|J\u0014\u0010Í\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0016J\u0007\u0010Î\u0001\u001a\u00020|J\u0011\u0010Ï\u0001\u001a\u00020|2\b\u0010Ð\u0001\u001a\u00030\u008b\u0001J\u0011\u0010Ñ\u0001\u001a\u00020|2\b\u0010Ò\u0001\u001a\u00030\u008b\u0001J\u0019\u0010Ó\u0001\u001a\u00020|2\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0017J\u0011\u0010Ô\u0001\u001a\u00020|2\b\u0010Õ\u0001\u001a\u00030Ö\u0001J\"\u0010×\u0001\u001a\u00020|2\t\b\u0001\u0010\u008c\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0086\u0001J\u0017\u0010Ø\u0001\u001a\u00020|2\u000e\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ú\u0001J\u0017\u0010Û\u0001\u001a\u00020|2\u000e\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ý\u0001J$\u0010Þ\u0001\u001a\u00020|2\n\b\u0001\u0010ß\u0001\u001a\u00030à\u00012\r\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J\u001a\u0010Þ\u0001\u001a\u00020|2\u000f\u0010á\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016J\u0011\u0010â\u0001\u001a\u00020|2\b\u0010ã\u0001\u001a\u00030\u008b\u0001J\u000f\u0010â\u0001\u001a\u00020|2\u0006\u0010\u0007\u001a\u00020\bJ)\u0010ä\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J\u0011\u0010å\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0014J\u0014\u0010æ\u0001\u001a\u00020|2\t\u0010ç\u0001\u001a\u0004\u0018\u00010jH\u0016J)\u0010è\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J\u001b\u0010é\u0001\u001a\u00020|2\u0010\u0010á\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0088\u0001H\u0016J\u0019\u0010ê\u0001\u001a\u00020|2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0017J\u001a\u0010ë\u0001\u001a\u00020|2\u000f\u0010á\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016J\u001c\u0010ì\u0001\u001a\u00020|2\b\u0010í\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010î\u0001\u001a\u00020|2\t\u0010ï\u0001\u001a\u0004\u0018\u00010\\H\u0016J\u001c\u0010ð\u0001\u001a\u00020\u00142\b\u0010í\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010ñ\u0001\u001a\u00020|2\t\u0010ï\u0001\u001a\u0004\u0018\u00010^H\u0016J\u001c\u0010ò\u0001\u001a\u00020|2\b\u0010í\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010ó\u0001\u001a\u00020|2\t\u0010ï\u0001\u001a\u0004\u0018\u00010`H\u0016J\u001c\u0010ô\u0001\u001a\u00020\u00142\b\u0010í\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010õ\u0001\u001a\u00020|2\t\u0010ï\u0001\u001a\u0004\u0018\u00010bH\u0016J\u001c\u0010ö\u0001\u001a\u00020|2\b\u0010÷\u0001\u001a\u00030ø\u00012\u0007\u0010\u008c\u0001\u001a\u00020\bH\u0014R(\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@BX\u0084.¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R0\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0013\u0010)\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00101\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018R\u0011\u00107\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b8\u00103R\u001a\u00109\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010\u0018R\u0013\u0010<\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b=\u00100R\u0011\u0010>\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b?\u00103R\u001a\u0010@\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R\u0011\u0010C\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bD\u00103R\u001a\u0010E\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0016\"\u0004\bG\u0010\u0018R\u001a\u0010H\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0016\"\u0004\bI\u0010\u0018R\u001a\u0010J\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010\u0018R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010L\u001a\u00020M8F¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010P\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010W\u001a\u0004\u0018\u00010MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010O\"\u0004\bY\u0010ZR\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010c\u001a\u0004\u0018\u00010dX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0010\u0010i\u001a\u0004\u0018\u00010jX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010m\u001a\u00020d2\u0006\u0010\f\u001a\u00020d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u0010f\"\u0004\bo\u0010hR\u0011\u0010p\u001a\u00020l8F¢\u0006\u0006\u001a\u0004\bq\u0010rR*\u0010s\u001a\b\u0012\u0004\u0012\u00020d0t8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006û\u0001"}, m3940d2 = {"Lcom/chad/library/adapter/base/BaseQuickAdapter;", ExifInterface.f6164ex, "VH", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapterModuleImp;", "Lcom/chad/library/adapter/base/listener/BaseListenerImp;", "layoutResId", "", "data", "", "(ILjava/util/List;)V", "value", "Lcom/chad/library/adapter/base/animation/BaseAnimation;", "adapterAnimation", "getAdapterAnimation", "()Lcom/chad/library/adapter/base/animation/BaseAnimation;", "setAdapterAnimation", "(Lcom/chad/library/adapter/base/animation/BaseAnimation;)V", "animationEnable", "", "getAnimationEnable", "()Z", "setAnimationEnable", "(Z)V", "childClickViewIds", "Ljava/util/LinkedHashSet;", "childLongClickViewIds", "<set-?>", "Landroid/content/Context;", "context", "getContext", "()Landroid/content/Context;", "getData", "()Ljava/util/List;", "setData$com_github_CymChad_brvah", "(Ljava/util/List;)V", "draggableModule", "Lcom/chad/library/adapter/base/module/BaseDraggableModule;", "getDraggableModule", "()Lcom/chad/library/adapter/base/module/BaseDraggableModule;", "emptyLayout", "Landroid/widget/FrameLayout;", "getEmptyLayout", "()Landroid/widget/FrameLayout;", "footerLayout", "Landroid/widget/LinearLayout;", "getFooterLayout", "()Landroid/widget/LinearLayout;", "footerLayoutCount", "getFooterLayoutCount", "()I", "footerViewAsFlow", "getFooterViewAsFlow", "setFooterViewAsFlow", "footerViewPosition", "getFooterViewPosition", "footerWithEmptyEnable", "getFooterWithEmptyEnable", "setFooterWithEmptyEnable", "headerLayout", "getHeaderLayout", "headerLayoutCount", "getHeaderLayoutCount", "headerViewAsFlow", "getHeaderViewAsFlow", "setHeaderViewAsFlow", "headerViewPosition", "getHeaderViewPosition", "headerWithEmptyEnable", "getHeaderWithEmptyEnable", "setHeaderWithEmptyEnable", "isAnimationFirstOnly", "setAnimationFirstOnly", "isUseEmpty", "setUseEmpty", "loadMoreModule", "Lcom/chad/library/adapter/base/module/BaseLoadMoreModule;", "getLoadMoreModule", "()Lcom/chad/library/adapter/base/module/BaseLoadMoreModule;", "mDiffHelper", "Lcom/chad/library/adapter/base/diff/BrvahAsyncDiffer;", "mDraggableModule", "mEmptyLayout", "mFooterLayout", "mHeaderLayout", "mLastPosition", "mLoadMoreModule", "getMLoadMoreModule$com_github_CymChad_brvah", "setMLoadMoreModule$com_github_CymChad_brvah", "(Lcom/chad/library/adapter/base/module/BaseLoadMoreModule;)V", "mOnItemChildClickListener", "Lcom/chad/library/adapter/base/listener/OnItemChildClickListener;", "mOnItemChildLongClickListener", "Lcom/chad/library/adapter/base/listener/OnItemChildLongClickListener;", "mOnItemClickListener", "Lcom/chad/library/adapter/base/listener/OnItemClickListener;", "mOnItemLongClickListener", "Lcom/chad/library/adapter/base/listener/OnItemLongClickListener;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView$com_github_CymChad_brvah", "()Landroidx/recyclerview/widget/RecyclerView;", "setMRecyclerView$com_github_CymChad_brvah", "(Landroidx/recyclerview/widget/RecyclerView;)V", "mSpanSizeLookup", "Lcom/chad/library/adapter/base/listener/GridSpanSizeLookup;", "mUpFetchModule", "Lcom/chad/library/adapter/base/module/BaseUpFetchModule;", "recyclerView", "getRecyclerView", "setRecyclerView", "upFetchModule", "getUpFetchModule", "()Lcom/chad/library/adapter/base/module/BaseUpFetchModule;", "weakRecyclerView", "Ljava/lang/ref/WeakReference;", "weakRecyclerView$annotations", "()V", "getWeakRecyclerView", "()Ljava/lang/ref/WeakReference;", "setWeakRecyclerView", "(Ljava/lang/ref/WeakReference;)V", "addAnimation", "", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "addChildClickViewIds", "viewIds", "", "addChildLongClickViewIds", "addData", "(Ljava/lang/Object;)V", "position", "(ILjava/lang/Object;)V", "newData", "", "addFooterView", "view", "Landroid/view/View;", FirebaseAnalytics.C4375b.f24937Y, "orientation", "addHeaderView", "bindViewClickListener", "viewHolder", "viewType", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "checkModule", "compatibilityDataSizeChanged", "size", "convert", "item", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "payloads", "", "", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "createBaseGenericKInstance", "z", "Ljava/lang/Class;", "(Ljava/lang/Class;Landroid/view/View;)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "createBaseViewHolder", "(Landroid/view/View;)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "getChildClickViewIds", "getChildLongClickViewIds", "getDefItemCount", "getDefItemViewType", "getDiffHelper", "getDiffer", "getInstancedGenericKClass", "getItem", "(I)Ljava/lang/Object;", "getItemCount", "getItemId", "", "getItemOrNull", "getItemPosition", "(Ljava/lang/Object;)I", "getItemViewType", "getOnItemChildClickListener", "getOnItemChildLongClickListener", "getOnItemClickListener", "getOnItemLongClickListener", "getViewByPosition", "viewId", "hasEmptyView", "hasFooterLayout", "hasHeaderLayout", "isFixedViewType", "type", "onAttachedToRecyclerView", "onBindViewHolder", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;ILjava/util/List;)V", "onCreateDefViewHolder", "onCreateViewHolder", "onDetachedFromRecyclerView", "onItemViewHolderCreated", "onViewAttachedToWindow", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "remove", "removeAllFooterView", "removeAllHeaderView", "removeAt", "removeEmptyView", "removeFooterView", "footer", "removeHeaderView", "header", "replaceData", "setAnimationWithDefault", "animationType", "Lcom/chad/library/adapter/base/BaseQuickAdapter$AnimationType;", "setData", "setDiffCallback", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "setDiffConfig", "config", "Lcom/chad/library/adapter/base/diff/BrvahAsyncDifferConfig;", "setDiffNewData", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "list", "setEmptyView", "emptyView", "setFooterView", "setFullSpan", "setGridSpanSizeLookup", "spanSizeLookup", "setHeaderView", "setList", "setNewData", "setNewInstance", "setOnItemChildClick", "v", "setOnItemChildClickListener", C3158ac.AbstractC3159a.f21455a, "setOnItemChildLongClick", "setOnItemChildLongClickListener", "setOnItemClick", "setOnItemClickListener", "setOnItemLongClick", "setOnItemLongClickListener", "startAnim", "anim", "Landroid/animation/Animator;", "AnimationType", "Companion", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* loaded from: classes.dex */
public abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> extends RecyclerView.Adapter<VH> implements BaseListenerImp, BaseQuickAdapterModuleImp {

    /* renamed from: b */
    public static final int f14383b = 268435729;

    /* renamed from: c */
    public static final int f14384c = 268436002;

    /* renamed from: d */
    public static final int f14385d = 268436275;

    /* renamed from: e */
    public static final int f14386e = 268436821;

    /* renamed from: f */
    public static final C2290a f14387f = new C2290a(null);

    /* renamed from: A */
    private BaseDraggableModule f14388A;
    @Nullable

    /* renamed from: B */
    private BaseLoadMoreModule f14389B;
    @NotNull

    /* renamed from: C */
    private Context f14390C;
    @Nullable

    /* renamed from: D */
    private RecyclerView f14391D;

    /* renamed from: E */
    private final LinkedHashSet<Integer> f14392E;

    /* renamed from: F */
    private final LinkedHashSet<Integer> f14393F;

    /* renamed from: G */
    private final int f14394G;
    @NotNull

    /* renamed from: a */
    public WeakReference<RecyclerView> f14395a;
    @NotNull

    /* renamed from: g */
    private List<T> f14396g;

    /* renamed from: h */
    private boolean f14397h;

    /* renamed from: i */
    private boolean f14398i;

    /* renamed from: j */
    private boolean f14399j;

    /* renamed from: k */
    private boolean f14400k;

    /* renamed from: l */
    private boolean f14401l;

    /* renamed from: m */
    private boolean f14402m;

    /* renamed from: n */
    private boolean f14403n;
    @Nullable

    /* renamed from: o */
    private BaseAnimation f14404o;

    /* renamed from: p */
    private BrvahAsyncDiffer<T> f14405p;

    /* renamed from: q */
    private LinearLayout f14406q;

    /* renamed from: r */
    private LinearLayout f14407r;

    /* renamed from: s */
    private FrameLayout f14408s;

    /* renamed from: t */
    private int f14409t;

    /* renamed from: u */
    private GridSpanSizeLookup f14410u;

    /* renamed from: v */
    private OnItemClickListener f14411v;

    /* renamed from: w */
    private OnItemLongClickListener f14412w;

    /* renamed from: x */
    private OnItemChildClickListener f14413x;

    /* renamed from: y */
    private OnItemChildLongClickListener f14414y;

    /* renamed from: z */
    private BaseUpFetchModule f14415z;

    /* compiled from: BaseQuickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m3940d2 = {"Lcom/chad/library/adapter/base/BaseQuickAdapter$AnimationType;", "", "(Ljava/lang/String;I)V", "AlphaIn", "ScaleIn", "SlideInBottom", "SlideInLeft", "SlideInRight", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public enum AnimationType {
        AlphaIn,
        ScaleIn,
        SlideInBottom,
        SlideInLeft,
        SlideInRight
    }

    @JvmOverloads
    public BaseQuickAdapter(@LayoutRes int i) {
        this(i, null, 2, null);
    }

    @Annotations(message = "Please use recyclerView", replaceWith = @ReplaceWith(expression = "recyclerView", imports = {}))
    /* renamed from: p */
    public static /* synthetic */ void m27186p() {
    }

    /* renamed from: a */
    protected abstract void mo27014a(@NotNull VH vh, T t);

    /* renamed from: a */
    protected void mo27013a(@NotNull VH holder, T t, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a_ */
    public boolean mo26836a_(int i) {
        return i == 268436821 || i == 268435729 || i == 268436275 || i == 268436002;
    }

    @JvmOverloads
    /* renamed from: b */
    public final int m27245b(@NotNull View view) {
        return m27259a(this, view, 0, 0, 6, null);
    }

    @JvmOverloads
    /* renamed from: c */
    public final int m27233c(@NotNull View view) {
        return m27239b(this, view, 0, 0, 6, null);
    }

    /* renamed from: d */
    protected void m27218d(@NotNull VH viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
    }

    @JvmOverloads
    /* renamed from: e */
    public final int m27214e(@NotNull View view) {
        return m27229c(this, view, 0, 0, 6, null);
    }

    @JvmOverloads
    /* renamed from: e */
    public final int m27213e(@NotNull View view, int i) {
        return m27259a(this, view, i, 0, 4, null);
    }

    @JvmOverloads
    /* renamed from: f */
    public final int m27209f(@NotNull View view) {
        return m27219d(this, view, 0, 0, 6, null);
    }

    @JvmOverloads
    /* renamed from: f */
    public final int m27208f(@NotNull View view, int i) {
        return m27239b(this, view, i, 0, 4, null);
    }

    @JvmOverloads
    /* renamed from: g */
    public final int m27203g(@NotNull View view, int i) {
        return m27229c(this, view, i, 0, 4, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @JvmOverloads
    /* renamed from: h */
    public final int m27198h(@NotNull View view, int i) {
        return m27219d(this, view, i, 0, 4, null);
    }

    /* renamed from: e */
    public static final /* synthetic */ LinearLayout m27212e(BaseQuickAdapter baseQuickAdapter) {
        LinearLayout linearLayout = baseQuickAdapter.f14406q;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        return linearLayout;
    }

    /* renamed from: f */
    public static final /* synthetic */ LinearLayout m27207f(BaseQuickAdapter baseQuickAdapter) {
        LinearLayout linearLayout = baseQuickAdapter.f14407r;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        return linearLayout;
    }

    /* renamed from: g */
    public static final /* synthetic */ FrameLayout m27202g(BaseQuickAdapter baseQuickAdapter) {
        FrameLayout frameLayout = baseQuickAdapter.f14408s;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
        }
        return frameLayout;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapterModuleImp
    @NotNull
    /* renamed from: a */
    public BaseLoadMoreModule mo26845a(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.checkParameterIsNotNull(baseQuickAdapter, "baseQuickAdapter");
        return BaseQuickAdapterModuleImp.C2344a.m26842a(this, baseQuickAdapter);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapterModuleImp
    @NotNull
    /* renamed from: b */
    public BaseUpFetchModule mo26844b(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.checkParameterIsNotNull(baseQuickAdapter, "baseQuickAdapter");
        return BaseQuickAdapterModuleImp.C2344a.m26841b(this, baseQuickAdapter);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapterModuleImp
    @NotNull
    /* renamed from: c */
    public BaseDraggableModule mo26843c(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.checkParameterIsNotNull(baseQuickAdapter, "baseQuickAdapter");
        return BaseQuickAdapterModuleImp.C2344a.m26840c(this, baseQuickAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC0959t tVar, int i) {
        mo26835c((BaseQuickAdapter<T, VH>) ((BaseViewHolder) tVar), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC0959t tVar, int i, List list) {
        mo26839a((BaseQuickAdapter<T, VH>) ((BaseViewHolder) tVar), i, (List<Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.AbstractC0959t tVar) {
        mo27016a((BaseQuickAdapter<T, VH>) ((BaseViewHolder) tVar));
    }

    public /* synthetic */ BaseQuickAdapter(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    @JvmOverloads
    public BaseQuickAdapter(@LayoutRes int i, @Nullable ArrayList arrayList) {
        this.f14394G = i;
        this.f14396g = arrayList == null ? new ArrayList() : arrayList;
        this.f14399j = true;
        this.f14403n = true;
        this.f14409t = -1;
        m27268a();
        this.f14392E = new LinkedHashSet<>();
        this.f14393F = new LinkedHashSet<>();
    }

    /* compiled from: BaseQuickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m3940d2 = {"Lcom/chad/library/adapter/base/BaseQuickAdapter$Companion;", "", "()V", "EMPTY_VIEW", "", "FOOTER_VIEW", "HEADER_VIEW", "LOAD_MORE_VIEW", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$a */
    /* loaded from: classes.dex */
    public static final class C2290a {
        private C2290a() {
        }

        public /* synthetic */ C2290a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    /* renamed from: b */
    public final List<T> m27247b() {
        return this.f14396g;
    }

    /* renamed from: c */
    public final void m27226c(@NotNull List<T> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f14396g = list;
    }

    /* renamed from: a */
    public final void m27249a(boolean z) {
        this.f14397h = z;
    }

    /* renamed from: c */
    public final boolean m27234c() {
        return this.f14397h;
    }

    /* renamed from: b */
    public final void m27236b(boolean z) {
        this.f14398i = z;
    }

    /* renamed from: d */
    public final boolean m27224d() {
        return this.f14398i;
    }

    /* renamed from: c */
    public final void m27225c(boolean z) {
        this.f14399j = z;
    }

    /* renamed from: e */
    public final boolean m27215e() {
        return this.f14399j;
    }

    /* renamed from: d */
    public final void m27216d(boolean z) {
        this.f14400k = z;
    }

    /* renamed from: f */
    public final boolean m27210f() {
        return this.f14400k;
    }

    /* renamed from: e */
    public final void m27211e(boolean z) {
        this.f14401l = z;
    }

    /* renamed from: g */
    public final boolean m27205g() {
        return this.f14401l;
    }

    /* renamed from: f */
    public final void m27206f(boolean z) {
        this.f14402m = z;
    }

    /* renamed from: h */
    public final boolean m27200h() {
        return this.f14402m;
    }

    /* renamed from: g */
    public final void m27201g(boolean z) {
        this.f14403n = z;
    }

    /* renamed from: i */
    public final boolean m27197i() {
        return this.f14403n;
    }

    @Nullable
    /* renamed from: j */
    public final BaseAnimation m27196j() {
        return this.f14404o;
    }

    /* renamed from: a */
    public final void m27255a(@Nullable BaseAnimation bVar) {
        this.f14402m = true;
        this.f14404o = bVar;
    }

    @NotNull
    /* renamed from: k */
    public final BaseLoadMoreModule m27195k() {
        BaseLoadMoreModule bVar = this.f14389B;
        if (bVar != null) {
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            return bVar;
        }
        throw new IllegalStateException("Please first implements LoadMoreModule".toString());
    }

    @NotNull
    /* renamed from: l */
    public final BaseUpFetchModule m27194l() {
        BaseUpFetchModule cVar = this.f14415z;
        if (cVar != null) {
            if (cVar == null) {
                Intrinsics.throwNpe();
            }
            return cVar;
        }
        throw new IllegalStateException("Please first implements UpFetchModule".toString());
    }

    @NotNull
    /* renamed from: m */
    public final BaseDraggableModule m27192m() {
        BaseDraggableModule aVar = this.f14388A;
        if (aVar != null) {
            if (aVar == null) {
                Intrinsics.throwNpe();
            }
            return aVar;
        }
        throw new IllegalStateException("Please first implements DraggableModule".toString());
    }

    /* renamed from: a */
    public final void m27253a(@Nullable BaseLoadMoreModule bVar) {
        this.f14389B = bVar;
    }

    @Nullable
    /* renamed from: n */
    public final BaseLoadMoreModule m27190n() {
        return this.f14389B;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: o */
    public final Context m27188o() {
        Context context = this.f14390C;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    /* renamed from: a */
    public final void m27250a(@NotNull WeakReference<RecyclerView> weakReference) {
        Intrinsics.checkParameterIsNotNull(weakReference, "<set-?>");
        this.f14395a = weakReference;
    }

    @NotNull
    /* renamed from: q */
    public final WeakReference<RecyclerView> m27184q() {
        WeakReference<RecyclerView> weakReference = this.f14395a;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weakRecyclerView");
        }
        return weakReference;
    }

    /* renamed from: a */
    public final void m27262a(@Nullable RecyclerView recyclerView) {
        this.f14391D = recyclerView;
    }

    @Nullable
    /* renamed from: r */
    public final RecyclerView m27183r() {
        return this.f14391D;
    }

    /* renamed from: b */
    public final void m27240b(@NotNull RecyclerView value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.f14391D = value;
    }

    @NotNull
    /* renamed from: s */
    public final RecyclerView m27182s() {
        RecyclerView recyclerView = this.f14391D;
        if (recyclerView != null) {
            if (recyclerView == null) {
                Intrinsics.throwNpe();
            }
            return recyclerView;
        }
        throw new IllegalStateException("Please get it after onAttachedToRecyclerView()".toString());
    }

    /* renamed from: a */
    private final void m27268a() {
        if (this instanceof LoadMoreModule) {
            this.f14389B = mo26845a((BaseQuickAdapter<?, ?>) this);
        }
        if (this instanceof UpFetchModule) {
            this.f14415z = mo26844b((BaseQuickAdapter<?, ?>) this);
        }
        if (this instanceof DraggableModule) {
            this.f14388A = mo26843c((BaseQuickAdapter<?, ?>) this);
        }
    }

    @NotNull
    /* renamed from: b */
    public VH onCreateViewHolder(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        if (i == 268435729) {
            LinearLayout linearLayout = this.f14406q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            ViewParent parent2 = linearLayout.getParent();
            if (parent2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent2;
                LinearLayout linearLayout2 = this.f14406q;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
                }
                viewGroup.removeView(linearLayout2);
            }
            LinearLayout linearLayout3 = this.f14406q;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            return m27266a((View) linearLayout3);
        } else if (i == 268436002) {
            BaseLoadMoreModule bVar = this.f14389B;
            if (bVar == null) {
                Intrinsics.throwNpe();
            }
            VH a = m27266a(bVar.m26910c().mo26850a(parent));
            BaseLoadMoreModule bVar2 = this.f14389B;
            if (bVar2 == null) {
                Intrinsics.throwNpe();
            }
            bVar2.m26917a(a);
            return a;
        } else if (i == 268436275) {
            LinearLayout linearLayout4 = this.f14407r;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            ViewParent parent3 = linearLayout4.getParent();
            if (parent3 instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) parent3;
                LinearLayout linearLayout5 = this.f14407r;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
                }
                viewGroup2.removeView(linearLayout5);
            }
            LinearLayout linearLayout6 = this.f14407r;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            return m27266a((View) linearLayout6);
        } else if (i != 268436821) {
            VH a2 = mo27019a(parent, i);
            mo27015a((BaseQuickAdapter<T, VH>) a2, i);
            BaseDraggableModule aVar = this.f14388A;
            if (aVar != null) {
                aVar.m26952a((BaseViewHolder) a2);
            }
            m27218d((BaseQuickAdapter<T, VH>) a2, i);
            return a2;
        } else {
            FrameLayout frameLayout = this.f14408s;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            }
            ViewParent parent4 = frameLayout.getParent();
            if (parent4 instanceof ViewGroup) {
                ViewGroup viewGroup3 = (ViewGroup) parent4;
                FrameLayout frameLayout2 = this.f14408s;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
                }
                viewGroup3.removeView(frameLayout2);
            }
            FrameLayout frameLayout3 = this.f14408s;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            }
            return m27266a((View) frameLayout3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = 1;
        if (m27276H()) {
            if (this.f14397h && m27178w()) {
                i = 2;
            }
            return (!this.f14398i || !m27281C()) ? i : i + 1;
        }
        BaseLoadMoreModule bVar = this.f14389B;
        if (bVar == null || !bVar.m26896l()) {
            i = 0;
        }
        return m27175z() + m27179v() + m27279E() + i;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (m27276H()) {
            boolean z = this.f14397h && m27178w();
            switch (i) {
                case 0:
                    return z ? f14383b : f14386e;
                case 1:
                    return z ? f14386e : f14385d;
                case 2:
                    return f14385d;
                default:
                    return f14386e;
            }
        } else {
            boolean w = m27178w();
            if (w && i == 0) {
                return f14383b;
            }
            if (w) {
                i--;
            }
            int size = this.f14396g.size();
            if (i < size) {
                return mo27009c(i);
            }
            return i - size < m27281C() ? f14385d : f14384c;
        }
    }

    /* renamed from: c */
    public void mo26835c(@NotNull VH holder, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        BaseUpFetchModule cVar = this.f14415z;
        if (cVar != null) {
            cVar.m26884b(i);
        }
        BaseLoadMoreModule bVar = this.f14389B;
        if (bVar != null) {
            bVar.m26913b(i);
        }
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 268435729) {
            return;
        }
        if (itemViewType == 268436002) {
            BaseLoadMoreModule bVar2 = this.f14389B;
            if (bVar2 != null) {
                bVar2.m26910c().m26851a(holder, i, bVar2.m26929a());
            }
        } else if (itemViewType != 268436275 && itemViewType != 268436821) {
            mo27014a((BaseQuickAdapter<T, VH>) holder, (VH) m27193l(i - m27175z()));
        }
    }

    /* renamed from: a */
    public void mo26839a(@NotNull VH holder, int i, @NotNull List<Object> payloads) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
        if (payloads.isEmpty()) {
            mo26835c((BaseQuickAdapter<T, VH>) holder, i);
            return;
        }
        BaseUpFetchModule cVar = this.f14415z;
        if (cVar != null) {
            cVar.m26884b(i);
        }
        BaseLoadMoreModule bVar = this.f14389B;
        if (bVar != null) {
            bVar.m26913b(i);
        }
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 268435729) {
            return;
        }
        if (itemViewType == 268436002) {
            BaseLoadMoreModule bVar2 = this.f14389B;
            if (bVar2 != null) {
                bVar2.m26910c().m26851a(holder, i, bVar2.m26929a());
            }
        } else if (itemViewType != 268436275 && itemViewType != 268436821) {
            mo27013a((BaseQuickAdapter<T, VH>) holder, (VH) m27193l(i - m27175z()), (List<? extends Object>) payloads);
        }
    }

    /* renamed from: a */
    public void mo27016a(@NotNull VH holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        VH vh = holder;
        super.onViewAttachedToWindow(vh);
        if (mo26836a_(holder.getItemViewType())) {
            m27263a((RecyclerView.AbstractC0959t) vh);
        } else {
            m27241b((RecyclerView.AbstractC0959t) vh);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f14395a = new WeakReference<>(recyclerView);
        this.f14391D = recyclerView;
        Context context = recyclerView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "recyclerView.context");
        this.f14390C = context;
        BaseDraggableModule aVar = this.f14388A;
        if (aVar != null) {
            aVar.m26957a(recyclerView);
        }
        RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.m36811a(new C2295f(layoutManager, gridLayoutManager.m36817a()));
        }
    }

    /* compiled from: BaseQuickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/chad/library/adapter/base/BaseQuickAdapter$onAttachedToRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$f */
    /* loaded from: classes.dex */
    public static final class C2295f extends GridLayoutManager.AbstractC0916b {

        /* renamed from: d */
        final /* synthetic */ RecyclerView.AbstractC0938f f14426d;

        /* renamed from: e */
        final /* synthetic */ GridLayoutManager.AbstractC0916b f14427e;

        C2295f(RecyclerView.AbstractC0938f fVar, GridLayoutManager.AbstractC0916b bVar) {
            this.f14426d = fVar;
            this.f14427e = bVar;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
        /* renamed from: a */
        public int mo7704a(int i) {
            int itemViewType = BaseQuickAdapter.this.getItemViewType(i);
            if (itemViewType == 268435729 && BaseQuickAdapter.this.m27210f()) {
                return 1;
            }
            if (itemViewType == 268436275 && BaseQuickAdapter.this.m27205g()) {
                return 1;
            }
            if (BaseQuickAdapter.this.f14410u == null) {
                return BaseQuickAdapter.this.mo26836a_(itemViewType) ? ((GridLayoutManager) this.f14426d).m36804b() : this.f14427e.mo7704a(i);
            }
            if (BaseQuickAdapter.this.mo26836a_(itemViewType)) {
                return ((GridLayoutManager) this.f14426d).m36804b();
            }
            GridSpanSizeLookup cVar = BaseQuickAdapter.this.f14410u;
            if (cVar == null) {
                Intrinsics.throwNpe();
            }
            return cVar.m26977a((GridLayoutManager) this.f14426d, itemViewType, i - BaseQuickAdapter.this.m27175z());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.f14391D = null;
    }

    /* renamed from: l */
    public T m27193l(@IntRange(from = 0) int i) {
        return this.f14396g.get(i);
    }

    @Nullable
    /* renamed from: m */
    public T m27191m(@IntRange(from = 0) int i) {
        return (T) CollectionsKt.getOrNull(this.f14396g, i);
    }

    /* renamed from: b */
    public int m27237b(@Nullable T t) {
        if (t == null || !(!this.f14396g.isEmpty())) {
            return -1;
        }
        return this.f14396g.indexOf(t);
    }

    @NotNull
    /* renamed from: t */
    public final LinkedHashSet<Integer> m27181t() {
        return this.f14392E;
    }

    /* renamed from: a */
    public final void m27248a(@IdRes @NotNull int... viewIds) {
        Intrinsics.checkParameterIsNotNull(viewIds, "viewIds");
        for (int i : viewIds) {
            this.f14392E.add(Integer.valueOf(i));
        }
    }

    @NotNull
    /* renamed from: u */
    public final LinkedHashSet<Integer> m27180u() {
        return this.f14393F;
    }

    /* renamed from: b */
    public final void m27235b(@IdRes @NotNull int... viewIds) {
        Intrinsics.checkParameterIsNotNull(viewIds, "viewIds");
        for (int i : viewIds) {
            this.f14393F.add(Integer.valueOf(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo27015a(@NotNull VH viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (this.f14411v != null) {
            viewHolder.itemView.setOnClickListener(new View$OnClickListenerC2291b(viewHolder));
        }
        if (this.f14412w != null) {
            viewHolder.itemView.setOnLongClickListener(new View$OnLongClickListenerC2292c(viewHolder));
        }
        if (this.f14413x != null) {
            Iterator<Integer> it = m27181t().iterator();
            while (it.hasNext()) {
                Integer id = it.next();
                View view = viewHolder.itemView;
                Intrinsics.checkExpressionValueIsNotNull(id, "id");
                View findViewById = view.findViewById(id.intValue());
                if (findViewById != null) {
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new View$OnClickListenerC2293d(viewHolder));
                }
            }
        }
        if (this.f14414y != null) {
            Iterator<Integer> it2 = m27180u().iterator();
            while (it2.hasNext()) {
                Integer id2 = it2.next();
                View view2 = viewHolder.itemView;
                Intrinsics.checkExpressionValueIsNotNull(id2, "id");
                View findViewById2 = view2.findViewById(id2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new View$OnLongClickListenerC2294e(viewHolder));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseQuickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\b¨\u0006\t"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "VH", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/chad/library/adapter/base/BaseQuickAdapter$bindViewClickListener$1$1"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$b */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC2291b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14418b;

        View$OnClickListenerC2291b(BaseViewHolder baseViewHolder) {
            this.f14418b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            int adapterPosition = this.f14418b.getAdapterPosition();
            if (adapterPosition != -1) {
                int z = adapterPosition - BaseQuickAdapter.this.m27175z();
                BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                baseQuickAdapter.m27265a(v, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseQuickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\b¨\u0006\t"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "VH", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick", "com/chad/library/adapter/base/BaseQuickAdapter$bindViewClickListener$2$1"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$c */
    /* loaded from: classes.dex */
    public static final class View$OnLongClickListenerC2292c implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14420b;

        View$OnLongClickListenerC2292c(BaseViewHolder baseViewHolder) {
            this.f14420b = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            int adapterPosition = this.f14420b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int z = adapterPosition - BaseQuickAdapter.this.m27175z();
            BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return baseQuickAdapter.m27244b(v, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseQuickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\b¨\u0006\n"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "VH", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/chad/library/adapter/base/BaseQuickAdapter$bindViewClickListener$3$1$1", "com/chad/library/adapter/base/BaseQuickAdapter$$special$$inlined$let$lambda$1"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$d */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC2293d implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14422b;

        View$OnClickListenerC2293d(BaseViewHolder baseViewHolder) {
            this.f14422b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            int adapterPosition = this.f14422b.getAdapterPosition();
            if (adapterPosition != -1) {
                int z = adapterPosition - BaseQuickAdapter.this.m27175z();
                BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                baseQuickAdapter.m27232c(v, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseQuickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\b¨\u0006\n"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "VH", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick", "com/chad/library/adapter/base/BaseQuickAdapter$bindViewClickListener$4$1$1", "com/chad/library/adapter/base/BaseQuickAdapter$$special$$inlined$let$lambda$2"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$e */
    /* loaded from: classes.dex */
    public static final class View$OnLongClickListenerC2294e implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14424b;

        View$OnLongClickListenerC2294e(BaseViewHolder baseViewHolder) {
            this.f14424b = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            int adapterPosition = this.f14424b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int z = adapterPosition - BaseQuickAdapter.this.m27175z();
            BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return baseQuickAdapter.m27222d(v, z);
        }
    }

    /* renamed from: a */
    protected void m27265a(@NotNull View v, int i) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        OnItemClickListener gVar = this.f14411v;
        if (gVar != null) {
            gVar.mo11096a(this, v, i);
        }
    }

    /* renamed from: b */
    protected boolean m27244b(@NotNull View v, int i) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        OnItemLongClickListener iVar = this.f14412w;
        if (iVar != null) {
            return iVar.m26971a(this, v, i);
        }
        return false;
    }

    /* renamed from: c */
    protected void m27232c(@NotNull View v, int i) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        OnItemChildClickListener eVar = this.f14413x;
        if (eVar != null) {
            eVar.m26976a(this, v, i);
        }
    }

    /* renamed from: d */
    protected boolean m27222d(@NotNull View v, int i) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        OnItemChildLongClickListener fVar = this.f14414y;
        if (fVar != null) {
            return fVar.m26975a(this, v, i);
        }
        return false;
    }

    /* renamed from: v */
    protected int m27179v() {
        return this.f14396g.size();
    }

    /* renamed from: c */
    protected int mo27009c(int i) {
        return super.getItemViewType(i);
    }

    @NotNull
    /* renamed from: a */
    protected VH mo27019a(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return m27230c(parent, this.f14394G);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: c */
    public VH m27230c(@NotNull ViewGroup parent, @LayoutRes int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return m27266a(AdapterUtils.m26853a(parent, i));
    }

    @NotNull
    /* renamed from: a */
    protected VH m27266a(@NotNull View view) {
        VH vh;
        Intrinsics.checkParameterIsNotNull(view, "view");
        Class<?> cls = null;
        for (Class<?> cls2 = getClass(); cls == null && cls2 != null; cls2 = cls2.getSuperclass()) {
            cls = m27252a(cls2);
        }
        if (cls == null) {
            vh = (VH) new BaseViewHolder(view);
        } else {
            vh = m27251a(cls, view);
        }
        return vh != null ? vh : (VH) new BaseViewHolder(view);
    }

    /* renamed from: a */
    private final Class<?> m27252a(Class<?> cls) {
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                return null;
            }
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            Intrinsics.checkExpressionValueIsNotNull(actualTypeArguments, "type.actualTypeArguments");
            for (Type type : actualTypeArguments) {
                if (type instanceof Class) {
                    if (BaseViewHolder.class.isAssignableFrom((Class) type)) {
                        return (Class) type;
                    }
                } else if (type instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) type).getRawType();
                    Intrinsics.checkExpressionValueIsNotNull(rawType, "temp.rawType");
                    if ((rawType instanceof Class) && BaseViewHolder.class.isAssignableFrom((Class) rawType)) {
                        return (Class) rawType;
                    }
                } else {
                    continue;
                }
            }
            return null;
        } catch (TypeNotPresentException e) {
            e.printStackTrace();
            return null;
        } catch (GenericSignatureFormatError e2) {
            e2.printStackTrace();
            return null;
        } catch (MalformedParameterizedTypeException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private final VH m27251a(Class<?> cls, View view) {
        try {
            if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(View.class);
                Intrinsics.checkExpressionValueIsNotNull(declaredConstructor, "z.getDeclaredConstructor(View::class.java)");
                declaredConstructor.setAccessible(true);
                Object newInstance = declaredConstructor.newInstance(view);
                if (newInstance != null) {
                    return (VH) ((BaseViewHolder) newInstance);
                }
                throw new TypeCastException("null cannot be cast to non-null type VH");
            }
            Constructor<?> declaredConstructor2 = cls.getDeclaredConstructor(getClass(), View.class);
            Intrinsics.checkExpressionValueIsNotNull(declaredConstructor2, "z.getDeclaredConstructor…aClass, View::class.java)");
            declaredConstructor2.setAccessible(true);
            Object newInstance2 = declaredConstructor2.newInstance(this, view);
            if (newInstance2 != null) {
                return (VH) ((BaseViewHolder) newInstance2);
            }
            throw new TypeCastException("null cannot be cast to non-null type VH");
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    protected void m27263a(@NotNull RecyclerView.AbstractC0959t holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        View view = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).m36549a(true);
        }
    }

    @Nullable
    /* renamed from: b */
    public final View m27246b(int i, @IdRes int i2) {
        BaseViewHolder baseViewHolder;
        RecyclerView recyclerView = this.f14391D;
        if (recyclerView == null || (baseViewHolder = (BaseViewHolder) recyclerView.findViewHolderForLayoutPosition(i)) == null) {
            return null;
        }
        return baseViewHolder.getViewOrNull(i2);
    }

    /* renamed from: a */
    public static /* synthetic */ int m27259a(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = -1;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.m27264a(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHeaderView");
    }

    @JvmOverloads
    /* renamed from: a */
    public final int m27264a(@NotNull View view, int i, int i2) {
        int y;
        RecyclerView.LayoutParams layoutParams;
        Intrinsics.checkParameterIsNotNull(view, "view");
        if (this.f14406q == null) {
            this.f14406q = new LinearLayout(view.getContext());
            LinearLayout linearLayout = this.f14406q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            linearLayout.setOrientation(i2);
            LinearLayout linearLayout2 = this.f14406q;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            if (i2 == 1) {
                layoutParams = new RecyclerView.LayoutParams(-1, -2);
            } else {
                layoutParams = new RecyclerView.LayoutParams(-2, -1);
            }
            linearLayout2.setLayoutParams(layoutParams);
        }
        LinearLayout linearLayout3 = this.f14406q;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        int childCount = linearLayout3.getChildCount();
        if (i < 0 || i > childCount) {
            i = childCount;
        }
        LinearLayout linearLayout4 = this.f14406q;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        linearLayout4.addView(view, i);
        LinearLayout linearLayout5 = this.f14406q;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        if (linearLayout5.getChildCount() == 1 && (y = m27176y()) != -1) {
            notifyItemInserted(y);
        }
        return i;
    }

    /* renamed from: b */
    public static /* synthetic */ int m27239b(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.m27243b(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeaderView");
    }

    @JvmOverloads
    /* renamed from: b */
    public final int m27243b(@NotNull View view, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        if (this.f14406q != null) {
            LinearLayout linearLayout = this.f14406q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            if (linearLayout.getChildCount() > i) {
                LinearLayout linearLayout2 = this.f14406q;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
                }
                linearLayout2.removeViewAt(i);
                LinearLayout linearLayout3 = this.f14406q;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
                }
                linearLayout3.addView(view, i);
                return i;
            }
        }
        return m27264a(view, i, i2);
    }

    /* renamed from: w */
    public final boolean m27178w() {
        if (this.f14406q == null) {
            return false;
        }
        LinearLayout linearLayout = this.f14406q;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
        }
        return linearLayout.getChildCount() > 0;
    }

    /* renamed from: d */
    public final void m27223d(@NotNull View header) {
        int y;
        Intrinsics.checkParameterIsNotNull(header, "header");
        if (m27178w()) {
            LinearLayout linearLayout = this.f14406q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            linearLayout.removeView(header);
            LinearLayout linearLayout2 = this.f14406q;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            if (linearLayout2.getChildCount() == 0 && (y = m27176y()) != -1) {
                notifyItemRemoved(y);
            }
        }
    }

    /* renamed from: x */
    public final void m27177x() {
        if (m27178w()) {
            LinearLayout linearLayout = this.f14406q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            }
            linearLayout.removeAllViews();
            int y = m27176y();
            if (y != -1) {
                notifyItemRemoved(y);
            }
        }
    }

    /* renamed from: y */
    public final int m27176y() {
        return (!m27276H() || this.f14397h) ? 0 : -1;
    }

    /* renamed from: z */
    public final int m27175z() {
        return m27178w() ? 1 : 0;
    }

    @Nullable
    /* renamed from: A */
    public final LinearLayout m27283A() {
        if (this.f14406q == null) {
            return null;
        }
        LinearLayout linearLayout = this.f14406q;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
        return linearLayout;
    }

    /* renamed from: c */
    public static /* synthetic */ int m27229c(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = -1;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.m27231c(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFooterView");
    }

    @JvmOverloads
    /* renamed from: c */
    public final int m27231c(@NotNull View view, int i, int i2) {
        int D;
        RecyclerView.LayoutParams layoutParams;
        Intrinsics.checkParameterIsNotNull(view, "view");
        if (this.f14407r == null) {
            this.f14407r = new LinearLayout(view.getContext());
            LinearLayout linearLayout = this.f14407r;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            linearLayout.setOrientation(i2);
            LinearLayout linearLayout2 = this.f14407r;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            if (i2 == 1) {
                layoutParams = new RecyclerView.LayoutParams(-1, -2);
            } else {
                layoutParams = new RecyclerView.LayoutParams(-2, -1);
            }
            linearLayout2.setLayoutParams(layoutParams);
        }
        LinearLayout linearLayout3 = this.f14407r;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        int childCount = linearLayout3.getChildCount();
        if (i < 0 || i > childCount) {
            i = childCount;
        }
        LinearLayout linearLayout4 = this.f14407r;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        linearLayout4.addView(view, i);
        LinearLayout linearLayout5 = this.f14407r;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        if (linearLayout5.getChildCount() == 1 && (D = m27280D()) != -1) {
            notifyItemInserted(D);
        }
        return i;
    }

    /* renamed from: d */
    public static /* synthetic */ int m27219d(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.m27221d(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFooterView");
    }

    @JvmOverloads
    /* renamed from: d */
    public final int m27221d(@NotNull View view, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        if (this.f14407r != null) {
            LinearLayout linearLayout = this.f14407r;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            if (linearLayout.getChildCount() > i) {
                LinearLayout linearLayout2 = this.f14407r;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
                }
                linearLayout2.removeViewAt(i);
                LinearLayout linearLayout3 = this.f14407r;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
                }
                linearLayout3.addView(view, i);
                return i;
            }
        }
        return m27231c(view, i, i2);
    }

    /* renamed from: g */
    public final void m27204g(@NotNull View footer) {
        int D;
        Intrinsics.checkParameterIsNotNull(footer, "footer");
        if (m27281C()) {
            LinearLayout linearLayout = this.f14407r;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            linearLayout.removeView(footer);
            LinearLayout linearLayout2 = this.f14407r;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            if (linearLayout2.getChildCount() == 0 && (D = m27280D()) != -1) {
                notifyItemRemoved(D);
            }
        }
    }

    /* renamed from: B */
    public final void m27282B() {
        if (m27281C()) {
            LinearLayout linearLayout = this.f14407r;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            }
            linearLayout.removeAllViews();
            int D = m27280D();
            if (D != -1) {
                notifyItemRemoved(D);
            }
        }
    }

    /* renamed from: C */
    public final boolean m27281C() {
        if (this.f14407r == null) {
            return false;
        }
        LinearLayout linearLayout = this.f14407r;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
        }
        return linearLayout.getChildCount() > 0;
    }

    /* renamed from: D */
    public final int m27280D() {
        if (!m27276H()) {
            return m27175z() + this.f14396g.size();
        }
        int i = 1;
        if (this.f14397h && m27178w()) {
            i = 2;
        }
        if (this.f14398i) {
            return i;
        }
        return -1;
    }

    /* renamed from: E */
    public final int m27279E() {
        return m27281C() ? 1 : 0;
    }

    @Nullable
    /* renamed from: F */
    public final LinearLayout m27278F() {
        if (this.f14407r == null) {
            return null;
        }
        LinearLayout linearLayout = this.f14407r;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
        return linearLayout;
    }

    /* renamed from: h */
    public final void m27199h(@NotNull View emptyView) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkParameterIsNotNull(emptyView, "emptyView");
        int itemCount = getItemCount();
        int i = 0;
        if (this.f14408s == null) {
            this.f14408s = new FrameLayout(emptyView.getContext());
            FrameLayout frameLayout = this.f14408s;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            }
            ViewGroup.LayoutParams layoutParams2 = emptyView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams = new ViewGroup.LayoutParams(layoutParams2.width, layoutParams2.height);
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            frameLayout.setLayoutParams(layoutParams);
            z = true;
        } else {
            ViewGroup.LayoutParams layoutParams3 = emptyView.getLayoutParams();
            if (layoutParams3 != null) {
                FrameLayout frameLayout2 = this.f14408s;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
                }
                ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
                layoutParams4.width = layoutParams3.width;
                layoutParams4.height = layoutParams3.height;
                FrameLayout frameLayout3 = this.f14408s;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
                }
                frameLayout3.setLayoutParams(layoutParams4);
            }
            z = false;
        }
        FrameLayout frameLayout4 = this.f14408s;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
        }
        frameLayout4.removeAllViews();
        FrameLayout frameLayout5 = this.f14408s;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
        }
        frameLayout5.addView(emptyView);
        this.f14399j = true;
        if (z && m27276H()) {
            if (this.f14397h && m27178w()) {
                i = 1;
            }
            if (getItemCount() > itemCount) {
                notifyItemInserted(i);
            } else {
                notifyDataSetChanged();
            }
        }
    }

    /* renamed from: n */
    public final void m27189n(int i) {
        RecyclerView recyclerView = this.f14391D;
        if (recyclerView != null) {
            View view = LayoutInflater.from(recyclerView.getContext()).inflate(i, (ViewGroup) recyclerView, false);
            Intrinsics.checkExpressionValueIsNotNull(view, "view");
            m27199h(view);
        }
    }

    /* renamed from: G */
    public final void m27277G() {
        if (this.f14408s != null) {
            FrameLayout frameLayout = this.f14408s;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            }
            frameLayout.removeAllViews();
        }
    }

    /* renamed from: H */
    public final boolean m27276H() {
        if (this.f14408s != null) {
            FrameLayout frameLayout = this.f14408s;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            }
            if (frameLayout.getChildCount() != 0 && this.f14399j) {
                return this.f14396g.isEmpty();
            }
            return false;
        }
        return false;
    }

    @Nullable
    /* renamed from: I */
    public final FrameLayout m27275I() {
        if (this.f14408s == null) {
            return null;
        }
        FrameLayout frameLayout = this.f14408s;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
        return frameLayout;
    }

    /* renamed from: b */
    private final void m27241b(RecyclerView.AbstractC0959t tVar) {
        if (!this.f14402m) {
            return;
        }
        if (!this.f14403n || tVar.getLayoutPosition() > this.f14409t) {
            AlphaInAnimation aVar = this.f14404o;
            if (aVar == null) {
                aVar = new AlphaInAnimation(0.0f, 1, null);
            }
            View view = tVar.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
            for (Animator animator : aVar.mo27158a(view)) {
                m27267a(animator, tVar.getLayoutPosition());
            }
            this.f14409t = tVar.getLayoutPosition();
        }
    }

    /* renamed from: a */
    protected void m27267a(@NotNull Animator anim, int i) {
        Intrinsics.checkParameterIsNotNull(anim, "anim");
        anim.start();
    }

    /* renamed from: a */
    public final void m27260a(@NotNull AnimationType animationType) {
        AlphaInAnimation aVar;
        Intrinsics.checkParameterIsNotNull(animationType, "animationType");
        switch (C2319f.f14506a[animationType.ordinal()]) {
            case 1:
                aVar = new AlphaInAnimation(0.0f, 1, null);
                break;
            case 2:
                aVar = new ScaleInAnimation(0.0f, 1, null);
                break;
            case 3:
                aVar = new SlideInBottomAnimation();
                break;
            case 4:
                aVar = new SlideInLeftAnimation();
                break;
            case 5:
                aVar = new SlideInRightAnimation();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        m27255a(aVar);
    }

    @Annotations(message = "Please use setNewInstance(), This method will be removed in the next version", replaceWith = @ReplaceWith(expression = "setNewInstance(data)", imports = {}))
    /* renamed from: d */
    public void m27217d(@Nullable List<T> list) {
        mo27092a((List) list);
    }

    /* renamed from: a */
    public void mo27092a(@Nullable List<T> list) {
        if (list != this.f14396g) {
            if (list == null) {
                list = new ArrayList();
            }
            this.f14396g = list;
            BaseLoadMoreModule bVar = this.f14389B;
            if (bVar != null) {
                bVar.m26891q();
            }
            this.f14409t = -1;
            notifyDataSetChanged();
            BaseLoadMoreModule bVar2 = this.f14389B;
            if (bVar2 != null) {
                bVar2.m26895m();
            }
        }
    }

    @Annotations(message = "Please use setData()", replaceWith = @ReplaceWith(expression = "setData(newData)", imports = {}))
    /* renamed from: c */
    public void m27227c(@NotNull Collection<? extends T> newData) {
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        mo27094a((Collection) newData);
    }

    /* renamed from: a */
    public void mo27094a(@Nullable Collection<? extends T> collection) {
        List<T> list = this.f14396g;
        boolean z = false;
        if (collection != list) {
            list.clear();
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                this.f14396g.addAll(collection);
            }
        } else {
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                ArrayList arrayList = new ArrayList(collection);
                this.f14396g.clear();
                this.f14396g.addAll(arrayList);
            } else {
                this.f14396g.clear();
            }
        }
        BaseLoadMoreModule bVar = this.f14389B;
        if (bVar != null) {
            bVar.m26891q();
        }
        this.f14409t = -1;
        notifyDataSetChanged();
        BaseLoadMoreModule bVar2 = this.f14389B;
        if (bVar2 != null) {
            bVar2.m26895m();
        }
    }

    /* renamed from: b */
    public void mo27090b(@IntRange(from = 0) int i, T t) {
        if (i < this.f14396g.size()) {
            this.f14396g.set(i, t);
            notifyItemChanged(i + m27175z());
        }
    }

    /* renamed from: a */
    public void mo27117a(@IntRange(from = 0) int i, T t) {
        this.f14396g.add(i, t);
        notifyItemInserted(i + m27175z());
        m27185p(1);
    }

    /* renamed from: a */
    public void mo27095a(@NonNull T t) {
        this.f14396g.add(t);
        notifyItemInserted(this.f14396g.size() + m27175z());
        m27185p(1);
    }

    /* renamed from: a */
    public void mo27116a(@IntRange(from = 0) int i, @NotNull Collection<? extends T> newData) {
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        this.f14396g.addAll(i, newData);
        notifyItemRangeInserted(i + m27175z(), newData.size());
        m27185p(newData.size());
    }

    /* renamed from: b */
    public void mo27079b(@NonNull @NotNull Collection<? extends T> newData) {
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        this.f14396g.addAll(newData);
        notifyItemRangeInserted((this.f14396g.size() - newData.size()) + m27175z(), newData.size());
        m27185p(newData.size());
    }

    @Annotations(message = "Please use removeAt()", replaceWith = @ReplaceWith(expression = "removeAt(position)", imports = {}))
    /* renamed from: o */
    public void m27187o(@IntRange(from = 0) int i) {
        mo27077b_(i);
    }

    /* renamed from: b_ */
    public void mo27077b_(@IntRange(from = 0) int i) {
        if (i < this.f14396g.size()) {
            this.f14396g.remove(i);
            int z = i + m27175z();
            notifyItemRemoved(z);
            m27185p(0);
            notifyItemRangeChanged(z, this.f14396g.size() - z);
        }
    }

    /* renamed from: c */
    public void m27228c(T t) {
        int indexOf = this.f14396g.indexOf(t);
        if (indexOf != -1) {
            mo27077b_(indexOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public final void m27185p(int i) {
        if (this.f14396g.size() == i) {
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public final void m27261a(@NotNull DiffUtil.AbstractC1018e<T> diffCallback) {
        Intrinsics.checkParameterIsNotNull(diffCallback, "diffCallback");
        m27254a((BrvahAsyncDifferConfig) new BrvahAsyncDifferConfig.C2312a(diffCallback).m27029a());
    }

    /* renamed from: a */
    public final void m27254a(@NotNull BrvahAsyncDifferConfig<T> config) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        this.f14405p = new BrvahAsyncDiffer<>(this, config);
    }

    @Annotations(message = "User getDiffer()", replaceWith = @ReplaceWith(expression = "getDiffer()", imports = {}))
    @NotNull
    /* renamed from: J */
    public final BrvahAsyncDiffer<T> m27274J() {
        return m27273K();
    }

    @NotNull
    /* renamed from: K */
    public final BrvahAsyncDiffer<T> m27273K() {
        BrvahAsyncDiffer<T> aVar = this.f14405p;
        if (aVar != null) {
            if (aVar == null) {
                Intrinsics.throwNpe();
            }
            return aVar;
        }
        throw new IllegalStateException("Please use setDiffCallback() or setDiffConfig() first!".toString());
    }

    /* renamed from: b */
    public void mo27078b(@Nullable List<T> list) {
        if (m27276H()) {
            mo27092a((List) list);
            return;
        }
        BrvahAsyncDiffer<T> aVar = this.f14405p;
        if (aVar != null) {
            BrvahAsyncDiffer.m27045a(aVar, list, null, 2, null);
        }
    }

    /* renamed from: a */
    public void mo27107a(@NonNull @NotNull DiffUtil.C1017d diffResult, @NotNull List<T> list) {
        Intrinsics.checkParameterIsNotNull(diffResult, "diffResult");
        Intrinsics.checkParameterIsNotNull(list, "list");
        if (m27276H()) {
            mo27092a((List) list);
            return;
        }
        diffResult.m36226a(new BrvahListUpdateCallback(this));
        this.f14396g = list;
    }

    @Override // com.chad.library.adapter.base.p166g.BaseListenerImp
    /* renamed from: a */
    public void mo26982a(@Nullable GridSpanSizeLookup cVar) {
        this.f14410u = cVar;
    }

    @Override // com.chad.library.adapter.base.p166g.BaseListenerImp
    /* renamed from: a */
    public void mo26979a(@Nullable OnItemClickListener gVar) {
        this.f14411v = gVar;
    }

    @Override // com.chad.library.adapter.base.p166g.BaseListenerImp
    /* renamed from: a */
    public void mo26978a(@Nullable OnItemLongClickListener iVar) {
        this.f14412w = iVar;
    }

    @Override // com.chad.library.adapter.base.p166g.BaseListenerImp
    /* renamed from: a */
    public void mo26981a(@Nullable OnItemChildClickListener eVar) {
        this.f14413x = eVar;
    }

    @Override // com.chad.library.adapter.base.p166g.BaseListenerImp
    /* renamed from: a */
    public void mo26980a(@Nullable OnItemChildLongClickListener fVar) {
        this.f14414y = fVar;
    }

    @Nullable
    /* renamed from: L */
    public final OnItemClickListener m27272L() {
        return this.f14411v;
    }

    @Nullable
    /* renamed from: M */
    public final OnItemLongClickListener m27271M() {
        return this.f14412w;
    }

    @Nullable
    /* renamed from: N */
    public final OnItemChildClickListener m27270N() {
        return this.f14413x;
    }

    @Nullable
    /* renamed from: O */
    public final OnItemChildLongClickListener m27269O() {
        return this.f14414y;
    }
}
