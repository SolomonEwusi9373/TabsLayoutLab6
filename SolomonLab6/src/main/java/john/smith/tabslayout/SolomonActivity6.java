package john.smith.tabslayout;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

/**
 * Name: Solomon Ewusi
 * Student ID: N01659373

 * This activity sets up the TabLayout and ViewPager2 to allow
 * switching between two fragments.
 */

public class SolomonActivity6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Create a list of fragments to be displayed in ViewPager
        ArrayList<Fragment> fragmentList = new ArrayList<>();
        fragmentList.add(new LeftSo()); // First tab fragment
        fragmentList.add(new RightEw()); // Second tab fragment

        // Initialize ViewPager2 and set its adapter
        ViewPager2 viewPager = findViewById(R.id.solViewPager);
        viewPager.setAdapter(new ViewPagerAdapter(this, fragmentList));

        // Initialize TabLayout
        TabLayout tabLayout = findViewById(R.id.solTabLayout);

        // Attach TabLayout with ViewPager2 and set tab titles dynamically
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    if (position == 0) {
                        tab.setText(getString(R.string.tab_1)); // Using strings.xml
                    } else {
                        tab.setText(getString(R.string.tab_2)); // Using strings.xml
                    }
                }
        ).attach();
    }
}
