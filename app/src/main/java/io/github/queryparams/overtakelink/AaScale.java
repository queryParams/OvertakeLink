package io.github.queryparams.overtakelink;

import android.content.Context;

/**
 * Масштаб Android Auto в процентах от того, как было: одна настройка на все выводы (GAP Smart Tool, кабель
 * в прямом и совместимом режиме). Применяется к плотности, которую OvertakeLink уже решил отправить в этом режиме, —
 * с учётом разрешения и ограничения Android Auto (холст не ниже 450 dp): 100 % ничего не меняет, меньше — интерфейс
 * мельче, на экран помещается больше.
 */
public final class AaScale {
    public static final String PREF = "aaScale";
    public static final int MIN = 50;
    public static final int MAX = 100;
    public static final int STEP = 5;

    private AaScale() {
    }

    /** Сохранённый масштаб — в пределах и по шагу ползунка: подпись, ползунок и расчёт видят одно число. */
    public static int percent(Context c) {
        int p = c.getSharedPreferences("overtakelink", Context.MODE_PRIVATE).getInt(PREF, MAX);
        p = Math.max(MIN, Math.min(MAX, p));
        return MIN + Math.round((p - MIN) / (float) STEP) * STEP;
    }

    /** Плотность для Android Auto при масштабе p %; меньше — холст больше, ограничение 450 dp не нарушается. */
    public static int apply(int p, int density) {
        return p >= MAX || density <= 0 ? density : Math.max(1, Math.round(density * p / 100f));
    }
}
