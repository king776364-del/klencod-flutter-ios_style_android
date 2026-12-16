package com.example.iosstyledemo;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout root;
    private String page = "home";
    private String openedApp = "";
    private int accent = Color.rgb(75, 112, 235);

    private static final String[][] APPS = {
            {"الهاتف", "📞", "#37C979"}, {"الرسائل", "💬", "#36B7F5"}, {"الكاميرا", "📷", "#555B68"}, {"الصور", "🌄", "#F4A437"},
            {"الموسيقى", "🎵", "#F34A68"}, {"الساعة", "⏰", "#303747"}, {"التقويم", "📅", "#F7F7F7"}, {"الملاحظات", "📝", "#F8D34A"},
            {"الطقس", "☀️", "#55A9F7"}, {"الخرائط", "🗺️", "#54C57A"}, {"البريد", "✉️", "#4388F2"}, {"الإعدادات", "⚙️", "#7D8796"}
    };

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        render();
    }

    private void render() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        root.setPadding(dp(16), dp(10), dp(16), dp(8));
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(34, 68, 128), Color.rgb(79, 110, 185), Color.rgb(181, 147, 195)}));

        LinearLayout status = new LinearLayout(this);
        status.setGravity(Gravity.CENTER_VERTICAL);
        status.setPadding(dp(8), dp(3), dp(8), dp(8));
        TextView time = text(new SimpleDateFormat("h:mm", Locale.getDefault()).format(new Date()), 14, Color.WHITE, true);
        TextView statusRight = text("▮▮▮   Wi-Fi   ◉", 13, Color.WHITE, true);
        status.addView(time, new LinearLayout.LayoutParams(0, dp(28), 1));
        status.addView(statusRight);
        root.addView(status);

        View body;
        if ("home".equals(page)) body = makeHome();
        else if ("control".equals(page)) body = makeControl();
        else if ("settings".equals(page)) body = makeSettings();
        else body = makeAppPage();
        root.addView(body, new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setPadding(0, dp(6), 0, 0);
        TextView home = text("━━━", 22, Color.WHITE, true);
        home.setGravity(Gravity.CENTER);
        home.setOnClickListener(v -> { page = "home"; render(); });
        nav.addView(home, new LinearLayout.LayoutParams(dp(120), dp(30)));
        root.addView(nav);
        setContentView(root);
    }

    private View makeHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(4), dp(10), dp(4), dp(8));

        LinearLayout heading = new LinearLayout(this);
        heading.setOrientation(LinearLayout.VERTICAL);
        TextView date = text(new SimpleDateFormat("EEEE، d MMMM", new Locale("ar")).format(new Date()), 15, Color.WHITE, true);
        TextView clock = text(new SimpleDateFormat("h:mm", Locale.getDefault()).format(new Date()), 48, Color.WHITE, true);
        heading.addView(date);
        heading.addView(clock);
        content.addView(heading);

        LinearLayout widget = new LinearLayout(this);
        widget.setOrientation(LinearLayout.VERTICAL);
        widget.setPadding(dp(16), dp(12), dp(16), dp(12));
        widget.setBackground(round(Color.argb(75, 255, 255, 255), 22));
        TextView weather = text("☀️   ٢٤°     طقس لطيف\nصنعاء  ·  اضغط لفتح التطبيقات", 16, Color.WHITE, true);
        weather.setLineSpacing(dp(3), 1f);
        widget.addView(weather);
        LinearLayout.LayoutParams wp = new LinearLayout.LayoutParams(-1, -2);
        wp.setMargins(0, dp(8), 0, dp(17));
        content.addView(widget, wp);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);
        for (String[] app : APPS) {
            GridLayout.LayoutParams cell = new GridLayout.LayoutParams();
            cell.width = 0;
            cell.height = dp(98);
            cell.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            grid.addView(appIcon(app[0], app[1], Color.parseColor(app[2])), cell);
        }
        content.addView(grid);

        LinearLayout control = new LinearLayout(this);
        control.setGravity(Gravity.CENTER);
        control.setPadding(dp(12), dp(9), dp(12), dp(9));
        control.setBackground(round(Color.argb(60, 255, 255, 255), 18));
        TextView ctl = text("⌄   افتح مركز التحكم   ⌄", 14, Color.WHITE, true);
        control.addView(ctl);
        control.setOnClickListener(v -> { page = "control"; render(); });
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
        cp.setMargins(0, dp(10), 0, dp(6));
        content.addView(control, cp);
        scroll.addView(content);
        return scroll;
    }

    private View appIcon(String label, String emoji, int color) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);
        item.setPadding(dp(2), dp(5), dp(2), dp(8));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(93), 1);
        item.setLayoutParams(lp);

        TextView icon = text(emoji, 27, Color.WHITE, false);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(round(color, 19));
        item.addView(icon, new LinearLayout.LayoutParams(dp(55), dp(55)));
        TextView name = text(label, 11, Color.WHITE, true);
        name.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, dp(26));
        np.topMargin = dp(4);
        item.addView(name, np);
        item.setOnClickListener(v -> {
            openedApp = label;
            page = "الإعدادات".equals(label) ? "settings" : "app";
            render();
        });
        return item;
    }

    private View makeControl() {
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(2), dp(12), dp(2), dp(12));
        TextView title = text("مركز التحكم", 28, Color.WHITE, true);
        content.addView(title);
        TextView subtitle = text("اختصارات تجريبية داخل المحاكي", 14, Color.WHITE, false);
        subtitle.setPadding(0, dp(3), 0, dp(15));
        content.addView(subtitle);
        String[][] actions = {{"📶", "الاتصال"}, {"◉", "البلوتوث"}, {"🌙", "التركيز"}, {"✈️", "نمط الطيران"}};
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(2);
        for (String[] a : actions) {
            TextView tile = text(a[0] + "\n" + a[1], 17, Color.WHITE, true);
            tile.setGravity(Gravity.CENTER);
            tile.setBackground(round(Color.argb(90, 255, 255, 255), 22));
            GridLayout.LayoutParams p = new GridLayout.LayoutParams();
            p.width = 0; p.height = dp(82); p.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            p.setMargins(dp(4), dp(4), dp(4), dp(4));
            grid.addView(tile, p);
            tile.setOnClickListener(v -> tile.setAlpha(tile.getAlpha() == 1f ? .55f : 1f));
        }
        content.addView(grid);
        content.addView(section("سطوع الشاشة"));
        SeekBar brightness = new SeekBar(this);
        brightness.setProgress(75);
        content.addView(brightness);
        content.addView(section("الصوت"));
        SeekBar volume = new SeekBar(this);
        volume.setProgress(60);
        content.addView(volume);
        Button settings = button("فتح الإعدادات", accent);
        settings.setOnClickListener(v -> { page = "settings"; render(); });
        content.addView(settings, buttonParams());
        Button back = button("العودة إلى الشاشة الرئيسية", Color.argb(100, 255, 255, 255));
        back.setOnClickListener(v -> { page = "home"; render(); });
        content.addView(back, buttonParams());
        return content;
    }

    private View makeSettings() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        list.setPadding(dp(2), dp(8), dp(2), dp(14));
        TextView title = text("الإعدادات", 31, Color.WHITE, true);
        list.addView(title);
        TextView desc = text("واجهة إعدادات تجريبية — لا تغيّر إعدادات Android الحقيقية", 13, Color.WHITE, false);
        desc.setPadding(0, dp(3), 0, dp(10));
        list.addView(desc);
        String[] rows = {"وضع الطيران", "Wi-Fi", "Bluetooth", "الإشعارات", "الأصوات والاهتزاز", "الشاشة والسطوع", "الخلفية", "الخصوصية والأمان", "حول هذا التطبيق"};
        for (int i = 0; i < rows.length; i++) {
            if (i == 0 || i == 3 || i == 6 || i == 8) list.addView(section(i == 0 ? "الاتصال" : i == 3 ? "التنبيهات" : i == 6 ? "التخصيص" : "النظام"));
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(14), dp(4), dp(14), dp(4));
            row.setBackground(round(Color.argb(72, 255, 255, 255), 16));
            TextView label = text(rows[i], 15, Color.WHITE, true);
            row.addView(label, new LinearLayout.LayoutParams(0, dp(50), 1));
            if (i <= 1) {
                Switch toggle = new Switch(this);
                toggle.setChecked(i == 1);
                row.addView(toggle);
            } else {
                TextView arrow = text("‹", 23, Color.WHITE, true);
                row.addView(arrow);
                row.setOnClickListener(v -> showMessage("" + rows[0], "هذا الخيار للعرض فقط في المحاكي."));
            }
            LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, -2);
            rp.setMargins(0, dp(3), 0, dp(3));
            list.addView(row, rp);
        }
        Button home = button("الرجوع للرئيسية", accent);
        home.setOnClickListener(v -> { page = "home"; render(); });
        list.addView(home, buttonParams());
        scroll.addView(list);
        return scroll;
    }

    private View makeAppPage() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(3), dp(8), dp(3), dp(12));
        TextView title = text(openedApp, 30, Color.WHITE, true);
        content.addView(title);
        TextView intro = text("تطبيق تجريبي ضمن محاكاة واجهة الهاتف", 14, Color.WHITE, false);
        intro.setPadding(0, dp(4), 0, dp(15));
        content.addView(intro);
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(18), dp(18), dp(18));
        card.setBackground(round(Color.argb(82, 255, 255, 255), 22));
        String description;
        if ("الرسائل".equals(openedApp)) description = "لا توجد محادثات بعد.\nابدأ محادثة تجريبية جديدة.";
        else if ("الهاتف".equals(openedApp)) description = "المفضلة     الأخيرة     جهات الاتصال\n\nلوحة اتصال تجريبية — لا تُجري مكالمات حقيقية.";
        else if ("الكاميرا".equals(openedApp)) description = "📷\n\nمعاينة كاميرا توضيحية فقط.\nلا يتم الوصول إلى كاميرا الجهاز.";
        else if ("الصور".equals(openedApp)) description = "مكتبتك فارغة\nستظهر الصور هنا عند ربط التطبيق بألبوم Android.";
        else if ("الموسيقى".equals(openedApp)) description = "♫   لا توجد مقاطع قيد التشغيل\n\nمشغل موسيقى تجريبي.";
        else if ("الطقس".equals(openedApp)) description = "☀️   ٢٤°\nسماء صافية\nالبيانات المعروضة نموذجية وليست توقعات مباشرة.";
        else if ("التقويم".equals(openedApp)) description = new SimpleDateFormat("EEEE، d MMMM yyyy", new Locale("ar")).format(new Date()) + "\n\nلا توجد أحداث.";
        else if ("الملاحظات".equals(openedApp)) description = "ملاحظة جديدة\nاضغط أدناه لإضافة نص تجريبي.";
        else if ("الساعة".equals(openedApp)) description = new SimpleDateFormat("h:mm:ss a", Locale.getDefault()).format(new Date()) + "\n\nمنبّه  ·  مؤقّت  ·  ساعة إيقاف";
        else if ("الخرائط".equals(openedApp)) description = "🗺️\n\nخريطة تجريبية. لا يتم تحديد موقعك.";
        else description = "صندوق الوارد فارغ\n\nواجهة تطبيق تجريبية.";
        TextView details = text(description, 18, Color.WHITE, true);
        details.setGravity(Gravity.CENTER);
        details.setMinHeight(dp(190));
        card.addView(details, new LinearLayout.LayoutParams(-1, -2));
        content.addView(card);
        if ("الملاحظات".equals(openedApp)) {
            Button add = button("إضافة ملاحظة تجريبية", accent);
            add.setOnClickListener(v -> showMessage("تمت الإضافة", "أُضيفت ملاحظة محلية مؤقتة."));
            content.addView(add, buttonParams());
        }
        Button home = button("العودة إلى الشاشة الرئيسية", accent);
        home.setOnClickListener(v -> { page = "home"; render(); });
        content.addView(home, buttonParams());
        scroll.addView(content);
        return scroll;
    }

    private TextView section(String label) {
        TextView t = text(label, 15, Color.WHITE, true);
        t.setPadding(dp(5), dp(13), dp(5), dp(6));
        return t;
    }

    private Button button(String label, int color) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(14);
        b.setAllCaps(false);
        b.setBackground(round(color, 18));
        return b;
    }

    private LinearLayout.LayoutParams buttonParams() {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(50));
        p.setMargins(0, dp(8), 0, dp(4));
        return p;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        t.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return t;
    }

    private GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private int dp(float value) { return (int) (value * getResources().getDisplayMetrics().density + 0.5f); }

    private void showMessage(String title, String message) {
        new android.app.AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("حسنًا", (d, w) -> d.dismiss())
                .show();
    }

    @Override public void onBackPressed() {
        if (!"home".equals(page)) {
            page = "home";
            render();
        } else {
            super.onBackPressed();
        }
    }
}
