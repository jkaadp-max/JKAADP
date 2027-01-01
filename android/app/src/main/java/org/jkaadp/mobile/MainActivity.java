package org.jkaadp.mobile;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.Intent;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int GREEN = Color.rgb(22, 75, 59);
    private static final int DARK = Color.rgb(12, 48, 40);
    private static final int CREAM = Color.rgb(247, 244, 235);
    private static final int GOLD = Color.rgb(217, 164, 65);
    private LinearLayout page;
    private String current = "Home";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(DARK);
        getWindow().setNavigationBarColor(DARK);
        showPage(state == null ? "Home" : state.getString("page", "Home"));
    }

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setLineSpacing(dp(3), 1f);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private void showPage(String name) {
        current = name;
        LinearLayout root = column();
        root.setBackgroundColor(CREAM);

        LinearLayout header = column();
        header.setPadding(dp(20), dp(18), dp(20), dp(18));
        header.setBackgroundColor(DARK);
        TextView brand = text("JKAADP", 25, Color.WHITE, true);
        TextView subtitle = text("Jammu Kashmir All Alliance Democratic Party", 12, Color.rgb(226, 232, 224), false);
        header.addView(brand); header.addView(subtitle);
        root.addView(header);

        LinearLayout tabs = new LinearLayout(this);
        tabs.setPadding(dp(8), dp(8), dp(8), dp(8));
        tabs.setBackgroundColor(Color.WHITE);
        String[] names = {"Home", "About", "Principles", "Updates", "Organisation", "Contact"};
        for (String tab : names) {
            Button b = new Button(this);
            b.setText(tab); b.setTextSize(10); b.setAllCaps(false);
            b.setTextColor(tab.equals(name) ? Color.WHITE : GREEN);
            b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(tab.equals(name) ? GREEN : Color.rgb(238, 240, 233)));
            b.setPadding(dp(5), 0, dp(5), 0);
            LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-2, dp(42));
            bp.setMargins(dp(3), 0, dp(3), 0);
            tabs.addView(b, bp);
            b.setOnClickListener(v -> showPage(tab));
        }
        ScrollView tabScroll = new ScrollView(this);
        tabScroll.setHorizontalScrollBarEnabled(false);
        tabScroll.addView(tabs);
        root.addView(tabScroll, new LinearLayout.LayoutParams(-1, dp(58)));

        ScrollView scroll = new ScrollView(this);
        page = column();
        page.setPadding(dp(20), dp(24), dp(20), dp(32));
        addContent(name);
        scroll.addView(page);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1f));

        TextView footer = text("JKAADP  •  Public information app  •  Works offline", 11, Color.WHITE, false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(dp(8), dp(13), dp(8), dp(13));
        footer.setBackgroundColor(DARK);
        root.addView(footer);
        setContentView(root);
    }

    private void gap(int h) {
        View v = new View(this);
        page.addView(v, new LinearLayout.LayoutParams(1, dp(h)));
    }

    private void heading(String eyebrow, String title) {
        TextView e = text(eyebrow.toUpperCase(), 11, Color.rgb(160, 109, 24), true);
        page.addView(e); gap(5);
        page.addView(text(title, 27, DARK, true)); gap(12);
    }

    private void paragraph(String value) {
        page.addView(text(value, 16, Color.rgb(54, 66, 59), false));
        gap(14);
    }

    private void card(String title, String body) {
        LinearLayout c = column();
        c.setPadding(dp(17), dp(16), dp(17), dp(16));
        c.setBackgroundTintList(null);
        c.setBackgroundColor(Color.WHITE);
        c.addView(text(title, 18, GREEN, true)); gapInside(c, 7);
        c.addView(text(body, 14, Color.rgb(65, 76, 69), false));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, dp(12));
        page.addView(c, p);
    }

    private void gapInside(LinearLayout l, int h) {
        View v = new View(this); l.addView(v, new LinearLayout.LayoutParams(1, dp(h)));
    }

    private void action(String label, Runnable run) {
        Button b = new Button(this);
        b.setText(label); b.setAllCaps(false); b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(GREEN));
        page.addView(b, new LinearLayout.LayoutParams(-1, dp(50)));
        b.setOnClickListener(v -> run.run()); gap(10);
    }

    private void addContent(String name) {
        switch (name) {
            case "Home":
                heading("Welcome", "Jammu Kashmir All Alliance Democratic Party");
                paragraph("Welcome to the JKAADP information app. Explore party information, published announcements and public organisation details.");
                card("About JKAADP", "Read the party's introductory information and verified public details.");
                card("Latest updates", "Official announcements will be displayed here when they are published.");
                action("Read about JKAADP", () -> showPage("About"));
                action("View announcements", () -> showPage("Updates"));
                break;
            case "About":
                heading("About the party", "JKAADP at a glance");
                paragraph("Jammu Kashmir All Alliance Democratic Party (JKAADP) uses this app to provide a central place for public information about its identity, organisation and activities.");
                paragraph("This version contains starter information only. Approved and verified party details can be added in future releases.");
                break;
            case "Principles":
                heading("Party framework", "Principles & public priorities");
                card("Democratic participation", "Information about participation and public engagement.");
                card("Transparency", "Clear, verifiable public updates and organisational information.");
                card("Public service", "Documented community initiatives and service activities.");
                break;
            case "Updates":
                heading("News & announcements", "Latest information");
                card("No announcements yet", "There are no published announcements in this app at present. New verified updates can be added in a future release.");
                break;
            case "Organisation":
                heading("Party structure", "Organisation");
                paragraph("This section is reserved for verified leadership, office locations and organisational roles approved for public release.");
                card("Organisation details", "Official organisation details have not yet been added.");
                break;
            case "Contact":
                heading("Get in touch", "Contact JKAADP");
                paragraph("No verified public email address or phone number has been configured in this release.");
                card("Share the app", "Share the JKAADP app information with someone.");
                action("Share JKAADP", () -> {
                    Intent send = new Intent(Intent.ACTION_SEND);
                    send.setType("text/plain");
                    send.putExtra(Intent.EXTRA_TEXT, "JKAADP — Jammu Kashmir All Alliance Democratic Party");
                    startActivity(Intent.createChooser(send, "Share JKAADP"));
                });
                break;
            default:
                showPage("Home");
        }
    }

    @Override protected void onSaveInstanceState(Bundle out) {
        out.putString("page", current);
        super.onSaveInstanceState(out);
    }

    @Override public void onBackPressed() {
        if (!"Home".equals(current)) showPage("Home");
        else super.onBackPressed();
    }
}
