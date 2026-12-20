using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;

namespace PaintJob
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class PaintStudioWindow : Window
    {
        public PaintStudioWindow()
        {
            InitializeComponent();
        }

        // Added overload to accept a username so callers can pass one-argument constructor
        public string UserName { get; private set; }

        public PaintStudioWindow(string userName) : this()
        {
            UserName = userName;
        }

    }
}